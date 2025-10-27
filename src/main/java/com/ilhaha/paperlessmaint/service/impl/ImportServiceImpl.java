package com.ilhaha.paperlessmaint.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ilhaha.paperlessmaint.config.PaperlessProperties;
import com.ilhaha.paperlessmaint.constants.ImportConstants;
import com.ilhaha.paperlessmaint.mapper.*;
import com.ilhaha.paperlessmaint.model.dto.ChinaAddressDTO;
import com.ilhaha.paperlessmaint.model.entity.*;
import com.ilhaha.paperlessmaint.service.ImportService;
import com.ilhaha.paperlessmaint.utils.PinyinUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class ImportServiceImpl implements ImportService {

    @Resource
    private PaperlessProperties paperlessProperties;

    @Resource
    private OrganizationMapper organizationMapper;

    @Resource
    private SessionersMapper sessionersMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private PersonMapper personMapper;

    @Resource
    private OrganizationUsersMapper organizationUsersMapper;

    @Resource
    private UserRolesMapper userRolesMapper;

    @Resource
    private EquipmentMapper equipmentMapper;

    @Resource
    private ElevatorMapper elevatorMapper;

    @Resource
    @Lazy
    private ImportServiceImpl self;

    /**
     * 导入主方法：读取与校验 Excel，不开事务
     */
    @Override
    public Map<String, Object> importBaseData(MultipartFile[] files) {
        Map<String, Object> result = new LinkedHashMap<>();
        List<String> successList = new ArrayList<>();
        List<String> errorList = new ArrayList<>();

        if (files == null || files.length == 0) {
            result.put("status", "fail");
            result.put("message", "没有上传文件！");
            return result;
        }

        for (MultipartFile file : files) {
            String fileName = file.getOriginalFilename();
            try {
                if (fileName == null || !fileName.endsWith(".xlsx")) {
                    throw new IllegalArgumentException("文件格式不是Excel (.xlsx)");
                }

                //  1. 读取 Excel 并校验内容
                List<List<String>> dataList = readExcel(file);
                if (ObjectUtils.isEmpty(dataList)) {
                    throw new IllegalArgumentException("Excel未填写内容，已跳过【 " + fileName + " 】文件");
                }

                //  2. 调用独立事务方法导入单个文件
                self.importOneFileInTransaction(fileName, dataList);

                successList.add(fileName + " 导入成功，共插入 1 条账号数据、" + (dataList.size() - 1) + " 条数据电梯数据");
            } catch (Exception e) {
                e.printStackTrace();
                errorList.add(" 【 " + fileName + " 】导入失败，原因：" + e.getMessage());
            }
        }

        result.put("successFiles", successList);
        result.put("failedFiles", errorList);
        result.put("status", errorList.isEmpty() ? "success" : "partial");
        return result;
    }

    /**
     * 每个文件的导入执行独立事务
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public void importOneFileInTransaction(String fileName, List<List<String>> dataList) throws ParseException {
        List<String> accountInfo = dataList.get(0);
        String username = accountInfo.get(0);

        if (userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getUseName, username)) > 0) {
            throw new RuntimeException("用户名已存在");
        }

        String organizationName = accountInfo.get(3);
        if (!ObjectUtils.isEmpty(organizationMapper.selectCountByName(organizationName,paperlessProperties.getMtOrgFunType()))) {
            throw new RuntimeException("维保单位名称已存在");
        }

        String addressCode = accountInfo.get(4);
        ChinaAddressDTO chinaAddressDTO = organizationMapper.getAddress(addressCode);
        if (ObjectUtils.isEmpty(chinaAddressDTO)) {
            throw new RuntimeException("维保单位所在区编码填写错误，请参照工作簿《陕西省区编码》进行填写");
        }

        String orgCode = accountInfo.get(2);
        String privateAddress = accountInfo.get(5);
        String phone = accountInfo.get(1);
        Long createUserId = ImportConstants.CITY_USER_ID_MAP.get(chinaAddressDTO.getCityName());

        //  创建组织、人员、用户关系等
        Organization organization = buildMtOrg(orgCode, organizationName, createUserId, chinaAddressDTO, privateAddress, phone);
        organizationMapper.insert(organization);
        organizationMapper.insertEleMTOrg(organization.getId());

        Sessioners sessioners = buildSessioners(username, createUserId);
        sessionersMapper.insert(sessioners);

        Person person = buildPerson(username, phone, createUserId);
        personMapper.insert(person);

        User user = buildUser(person, username, sessioners);
        userMapper.insert(user);

        buildMtOrgAndUser(person, organization);
        buildUserAndRole(person);

        //  导入电梯数据
        if (dataList.size() > 1) {
            validateAndSaveElevators(organization.getId(), dataList);
        }
    }

    /**
     * 校验并保存电梯信息
     */
    private void validateAndSaveElevators(Long mtOrgId, List<List<String>> dataList) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        List<Integer> dateIndexes = Arrays.asList(11, 12, 13, 14, 15);

        for (int i = 1; i < dataList.size(); i++) {
            List<String> elevatorInfo = dataList.get(i);
            ArrayList<String> dateList = new ArrayList<>();
            //  校验日期字段
            for (Integer index : dateIndexes) {
                String fieldName = ImportConstants.ELEVATOR_TABLE_NOT_REQUIRED_HEAD.get(index);
                String dateStr = (index < elevatorInfo.size()) ? elevatorInfo.get(index) : null;

                if (!ObjectUtils.isEmpty(dateStr)) {
                    if (!dateStr.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
                        throw new RuntimeException(String.format(
                                "第 %d 行的【 %s 】格式错误，应为 yyyy-MM-dd，例如 2025-10-27",
                                ImportConstants.ELEVATOR_ROW_NUM + (i - 1), fieldName));
                    }
                    try {
                        sdf.parse(dateStr); // 解析校验日期合法性
                    } catch (ParseException e) {
                        throw new RuntimeException(String.format(
                                "第 %d 行的【 %s 】日期不合法，应为 yyyy-MM-dd，例如 2025-10-27",
                                ImportConstants.ELEVATOR_ROW_NUM + (i - 1), fieldName));
                    }

                }
                dateList.add(dateStr);
            }

            Equipment equipment = new Equipment();
            String equipmentGuid = UUID.randomUUID().toString().toUpperCase();
            equipment.setEquipmentGuid(equipmentGuid);
            // 电梯名称
            equipment.setEquipmentName(elevatorInfo.get(0));
            // 校验设备代码（判断在数据库是否存在）
            String equipmentCode = elevatorInfo.get(1);
            if (equipmentMapper.selectCount(new LambdaQueryWrapper<Equipment>()
                    .eq(Equipment::getEquipmentCode, equipmentCode)) > 0) {
                throw new RuntimeException(String.format("第 %d 行的设备代码【%s】系统中已存在！",
                        ImportConstants.ELEVATOR_ROW_NUM + (i - 1), equipmentCode));
            }
            equipment.setEquipmentCode(equipmentCode);
            // 设备品种
            equipment.setEquipmentType(ImportConstants.ELEVATOR_TYPE.get(elevatorInfo.get(2)));
            // 电梯所在区编码（判断是否正确）
            String eleAddressCode = elevatorInfo.get(4);
            ChinaAddressDTO chinaAddressDTO = organizationMapper.getAddress(eleAddressCode);
            if (ObjectUtils.isEmpty(chinaAddressDTO)) {
                throw new RuntimeException(String.format(
                        "第 %d 行的【 %s 】填写错误，请参照工作簿《陕西省区编码》进行填写",
                        ImportConstants.ELEVATOR_ROW_NUM + (i - 1),
                        ImportConstants.ELEVATOR_TABLE_REQUIRED_HEAD.get(4)
                ));
            }
            equipment.setChinaAddressID(chinaAddressDTO.getId());
            // 使用单位（数据库没有先添加）
            String cityName = chinaAddressDTO.getCityName();
            Long createdId = ImportConstants.CITY_USER_ID_MAP.get(cityName);
            String eleUseOrgName = elevatorInfo.get(3);
            Organization useOrg = organizationMapper.selectCountByName(eleUseOrgName, paperlessProperties.getUseOrgFunType());
            if (ObjectUtils.isEmpty(useOrg)) {
                useOrg = buildUseOrg(eleUseOrgName, createdId, chinaAddressDTO);
                organizationMapper.insert(useOrg);
                organizationMapper.insertEleUseOrg(useOrg.getId());
            }
            equipment.setEleUseOrgId(useOrg.getId());

            // 电梯安装地址
            String privateAddress = elevatorInfo.get(5);
            equipment.setPrivateAddress(privateAddress);
            // 设备型号
            String specificationModel = elevatorInfo.get(6);
            equipment.setSpecificationModel(ObjectUtils.isEmpty(specificationModel) ? null : specificationModel);
            // 出厂编号
            String utFactryNumber = elevatorInfo.get(7);
            equipment.setOutFactryNumber(ObjectUtils.isEmpty(utFactryNumber) ? null : utFactryNumber);
            // 制造单位名称（数据库没有先添加）
            String manufacturingUnit = elevatorInfo.get(8);
            if (!ObjectUtils.isEmpty(manufacturingUnit)) {
                Organization mfOrg = organizationMapper.selectCountByName(manufacturingUnit, paperlessProperties.getMfOrgFunType());
                if (ObjectUtils.isEmpty(mfOrg)) {
                    mfOrg = buildMfOrg(manufacturingUnit, createdId , chinaAddressDTO);
                    organizationMapper.insert(mfOrg);
                    //                organizationMapper.insertEleUseOrg(mfOrg.getId());
                }
                equipment.setManufacturingOrgId(mfOrg.getId());
                equipment.setManufacturingUnit(manufacturingUnit);
                equipment.setManufacturingUnitId(mfOrg.getId());
            }
            // 施工单位名称
            String constructionUnit = elevatorInfo.get(9);
            equipment.setConstructionUnit(ObjectUtils.isEmpty(constructionUnit) ? null : constructionUnit);
            // 安装单位名称
            String insUnit = elevatorInfo.get(10);
            equipment.setInsUnit(ObjectUtils.isEmpty(insUnit) ? null : insUnit);
            // 安装日期
            String insDateStr = dateList.get(0);
            equipment.setInsDateTime(ObjectUtils.isEmpty(insDateStr) ? null : sdf.parse(insDateStr));
            // 使用场所
            String usePlace = elevatorInfo.get(16);
            equipment.setUsePlace(ObjectUtils.isEmpty(usePlace) ? null : ImportConstants.ELEVATOR_USE_PLACE.get(usePlace));
            // 使用登记编号
            String useRegNumber = elevatorInfo.get(17);
            equipment.setUseRegNumber(ObjectUtils.isEmpty(useRegNumber) ? null : useRegNumber);
            // 使用单位内部编号
            String useInnerNumber = elevatorInfo.get(18);
            equipment.setUseInnerNumber(ObjectUtils.isEmpty(useInnerNumber) ? null : useInnerNumber);
            equipment.setActive(true);
            equipment.setDeleted(false);
            equipment.setCreationTime(new Date());
            equipment.setCreatorUserId(createdId);
            equipment.setRealIM(false);
            equipment.setEqipmentIoTStatus(0);
            equipment.setEquipmentStatus(10);
            equipment.setEqipmentRegStatus(0);
            equipment.setMTType(paperlessProperties.getMtType());
            equipment.setAPPId(paperlessProperties.getAppId());
            equipment.setEleMTOrgId(mtOrgId);
            equipment.setEleRegulatorOrgId(ImportConstants.CITY_REGULATOR_ORG_ID_MAP.get(cityName));
            equipment.setEleTestOrgId(ImportConstants.CITY_TEST_ORG_ID_MAP.get(cityName));
            equipment.setInsAdd(false);
            equipment.setMtFrom("0");
            equipmentMapper.insert(equipment);

            Elevator elevator = new Elevator();
            elevator.setEquipmentGuid(equipmentGuid);
            elevator.setElePhoneNumber(paperlessProperties.getEmergencyRescueCode());
            elevator.setLayerNumber(0);
            elevator.setStationNumber(0);
            elevator.setDoorNumber(0);
            elevator.setRatedSpeed(BigDecimal.ZERO);
            elevator.setRatedLoad(BigDecimal.ZERO);
            elevator.setElePowerType(0);
            elevator.setEleUseRegStatus(0);
            elevator.setEleMTResult(0);
            elevator.setEleTestRequest(0);
            elevator.setEquipmentOperType(0);
            elevator.setEmPreTest(false);
            elevator.setEmPreTestNumber(0);
            elevator.setTractionWheelRadius(BigDecimal.ZERO);
            elevator.setOnGroundLayerNumber(0);
            elevator.setUndergroundLayerNumber(0);
            elevator.setLayerHeight(BigDecimal.ZERO);
            elevator.setEleEMCode(elevatorMapper.getMaxEMCode());
            elevator.setHaveZeroLayper(false);
            elevator.setEleControlType(0);
            elevator.setHaveMonitoringHardware(false);
            String surveyDateStr = dateList.get(1);
            elevator.setSurveyDate(ObjectUtils.isEmpty(surveyDateStr) ? null : sdf.parse(surveyDateStr));
            String nextSurveyDateStr = dateList.get(2);
            elevator.setNextSurveyDate(ObjectUtils.isEmpty(nextSurveyDateStr) ? null : sdf.parse(nextSurveyDateStr));
            elevator.setLiftingHeight(BigDecimal.ZERO);
            String speedDateStr = dateList.get(3);
            elevator.setSpeedDate(ObjectUtils.isEmpty(speedDateStr) ? null : sdf.parse(speedDateStr));
            String nextSpeedDateStr = dateList.get(4);
            elevator.setNextSpeedDate(ObjectUtils.isEmpty(nextSpeedDateStr) ? null : sdf.parse(nextSpeedDateStr));
            elevator.setMagnetNo(0);
            elevator.setLightSensillum(0);
            elevator.setLiveType(0);
            elevator.setSerialType(false);
            elevator.setBaseStationNumber(0);
            elevator.setCascadeWidth(BigDecimal.ZERO);
            elevator.setCascadeSpeed(BigDecimal.ZERO);
            elevator.setTiltAngle(BigDecimal.ZERO);
            elevator.setTransCapacity(0);
            elevator.setHostPower(0);
            elevatorMapper.insert(elevator);
        }
    }

    private Organization buildMfOrg(String name, Long createUserId, ChinaAddressDTO chinaAddressDTO) {
        Organization organization = new Organization();
        organization.setOrganizationCode( PinyinUtils.getFirstLettersUp(name));
        organization.setOrganizationName(name);
        organization.setOrganizationShortName(name);
        organization.setRegLega(true);
        organization.setParentId(0);
        organization.setActive(true);
        organization.setDeleted(false);
        organization.setCreationTime(new Date());
        organization.setCreatorUserId(createUserId);
        organization.setChinaAddressID(chinaAddressDTO.getId());
        organization.setOrganizationType(0);
        organization.setAppId(paperlessProperties.getAppId());
        organization.setOrgFunType(paperlessProperties.getMfOrgFunType());
        return organization;
    }

    private Organization buildUseOrg(String name, Long createUserId,
                                    ChinaAddressDTO chinaAddressDTO) {
        Organization organization = new Organization();
        organization.setOrganizationCode( PinyinUtils.getFirstLettersUp(name));
        organization.setOrganizationName(name);
        organization.setOrganizationShortName(name);
        organization.setRegLega(true);
        organization.setParentId(0);
        organization.setActive(true);
        organization.setDeleted(false);
        organization.setCreationTime(new Date());
        organization.setCreatorUserId(createUserId);
        organization.setChinaAddressID(chinaAddressDTO.getId());
        organization.setOrganizationType(0);
        organization.setAppId(paperlessProperties.getAppId());
        organization.setOrgFunType(paperlessProperties.getUseOrgFunType());
        return organization;
    }

    private void buildUserAndRole(Person person) {
        UserRoles userRoles = new UserRoles();
        userRoles.setUserId(person.getPersonId());
        userRoles.setRoleId(paperlessProperties.getRoleId());
        userRolesMapper.insert(userRoles);
    }

    private void buildMtOrgAndUser(Person person, Organization organization) {
        OrganizationUsers organizationUsers = new OrganizationUsers();
        organizationUsers.setUserId(person.getPersonId());
        organizationUsers.setOrganizationId(organization.getId());
        organizationUsersMapper.insert(organizationUsers);
    }

    private User buildUser(Person person, String username, Sessioners sessioners) {
        User user = new User();
        user.setPersonId(person.getPersonId());
        user.setUseName(username);
        user.setNickName(username);
        user.setUserPassword(paperlessProperties.getPassword());
        user.setUserStatus(0);
        user.setUserType(0);
        user.setPasswordSalt(paperlessProperties.getPasswordSalt());
        user.setChangePWDOnNextLogin(false);
        user.setRealIM(true);
        user.setSessionerId(sessioners.getSessionerId());
        user.setLoginStatus(0);
        user.setUserClass(paperlessProperties.getUserClass());
        user.setSpecialPost(paperlessProperties.getSpecialPost());
        return user;
    }

    private Person buildPerson(String username, String phone, Long createUserId) {
        Person person = new Person();
        person.setName(username);
        person.setSex(1);
        person.setAge(18);
        person.setEmailValidate(false);
        person.setPhoneNumber(phone);
        person.setPhoneValidate(false);
        person.setActive(true);
        person.setDeleted(false);
        person.setLastModifierUserId(createUserId);
        person.setLastModificationTime(new Date());
        person.setCreationTime(new Date());
        person.setCreatorUserId(createUserId);
        person.setAppId(paperlessProperties.getAppId());
        person.setSourceId(0L);
        return person;
    }

    private Sessioners buildSessioners(String username, Long createUserId) {
        Sessioners sessioners = new Sessioners();
        sessioners.setSessionerCode(username);
        sessioners.setSessionerName(username);
        sessioners.setSessionerType(5);
        sessioners.setLastSessionStatus(0);
        sessioners.setRIMID(UUID.randomUUID().toString().toUpperCase());
        sessioners.setActive(true);
        sessioners.setDeleted(false);
        sessioners.setCreationTime(new Date());
        sessioners.setCreatorUserId(createUserId);
        return sessioners;
    }

    private Organization buildMtOrg(String code, String name, Long createUserId,
                                    ChinaAddressDTO chinaAddressDTO, String privateAddress, String phone) {
        Organization organization = new Organization();
        organization.setOrganizationCode(code);
        organization.setOrganizationName(name);
        organization.setOrganizationShortName(name);
        organization.setOrganizationType(paperlessProperties.getOrganizationType());
        organization.setRegLega(true);
        organization.setParentId(0);
        organization.setActive(true);
        organization.setDeleted(false);
        organization.setCreationTime(new Date());
        organization.setCreatorUserId(createUserId);
        organization.setChinaAddressID(chinaAddressDTO.getId());
        organization.setPrivateAddress(privateAddress);
        organization.setAppId(paperlessProperties.getAppId());
        organization.setOrgFunType(paperlessProperties.getMtOrgFunType());
        organization.setPhone400(phone);
        return organization;
    }

    /**
     * 读取 Excel 内容 + 基础校验
     */
    private List<List<String>> readExcel(MultipartFile file) throws Exception {
        List<List<String>> resultList = new ArrayList<>();
        Map<String, Integer> elevatorSecondCellMap = new HashMap<>();

        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(inputStream)) {

            Sheet sheet = workbook.getSheetAt(0);
            int lastRowNum = sheet.getLastRowNum();
            boolean lastElevatorValid = false;

            for (int i = ImportConstants.ACCOUNT_ROW_NUM - 1; i <= lastRowNum; i++) {
                Row row = sheet.getRow(i);

                // ===== 第5行：账号信息处理 =====
                if (i == ImportConstants.ACCOUNT_ROW_NUM - 1) {
                    List<String> rowData = new ArrayList<>();

                    for (int j = 0; j < ImportConstants.ACCOUNT_CELL_NUM; j++) {
                        Cell cell = (row == null) ? null : row.getCell(j);
                        String value = getCellValueAsString(cell);

                        if (value == null || value.trim().isEmpty()) {
                            int displayRow = i + 1;
                            throw new RuntimeException(
                                    String.format("Excel 文件无效：第 %d 行的【%s】未填写！",
                                            displayRow, ImportConstants.ACCOUNT_TABLE_HEAD.get(j))
                            );
                        }

                        rowData.add(value.trim());
                    }

                    resultList.add(rowData);
                    i = ImportConstants.ELEVATOR_ROW_NUM - 2;
                    continue;
                }

                // ===== 电梯信息处理部分 =====
                if (i >= ImportConstants.ELEVATOR_ROW_NUM - 1) {
                    boolean isRowEmpty = true;
                    if (row != null) {
                        for (Cell cell : row) {
                            if (cell != null && !getCellValueAsString(cell).trim().isEmpty()) {
                                isRowEmpty = false;
                                break;
                            }
                        }
                    }
                    if (isRowEmpty) {
                        break;
                    }

                    // 读取电梯信息
                    List<String> elevatorRow = new ArrayList<>();
                    int totalElevatorCols = ImportConstants.ELEVATOR_TABLE_REQUIRED_HEAD.size()
                            + ImportConstants.ELEVATOR_TABLE_NOT_REQUIRED_HEAD.size();

                    for (int j = 0; j < totalElevatorCols; j++) {
                        Cell cell = (row == null) ? null : row.getCell(j);
                        String value = getCellValueAsString(cell);
                        elevatorRow.add(value == null ? "" : value.trim());
                    }

                    // 检查当前电梯的必填项
                    for (int j = 0; j < ImportConstants.ELEVATOR_TABLE_REQUIRED_HEAD.size(); j++) {
                        String value = elevatorRow.get(j);
                        if (value.isEmpty()) {
                            int displayRow = i + 1;
                            throw new RuntimeException(
                                    String.format("Excel 文件无效：第 %d 行的【%s】未填写！",
                                            displayRow, ImportConstants.ELEVATOR_TABLE_REQUIRED_HEAD.get(j))
                            );
                        }
                    }

                    //  检查第二列是否重复（带“与第几行相同”的提示）
                    String secondCellValue = elevatorRow.size() > 1 ? elevatorRow.get(1) : "";
                    if (!secondCellValue.isEmpty()) {
                        if (elevatorSecondCellMap.containsKey(secondCellValue)) {
                            int previousRow = elevatorSecondCellMap.get(secondCellValue);
                            int displayRow = i + 1;
                            throw new RuntimeException(
                                    String.format("Excel 文件无效：第 %d 行的【%s】与第 %d 行相同（值：%s）！",
                                            displayRow,
                                            ImportConstants.ELEVATOR_TABLE_REQUIRED_HEAD.get(1),
                                            previousRow + 1, // Excel 行号
                                            secondCellValue)
                            );
                        } else {
                            elevatorSecondCellMap.put(secondCellValue, i);
                        }
                    }

                    // 检查当前行是否完整
                    lastElevatorValid = true;
                    for (int j = 0; j < ImportConstants.ELEVATOR_TABLE_REQUIRED_HEAD.size(); j++) {
                        if (elevatorRow.get(j).isEmpty()) {
                            lastElevatorValid = false;
                            break;
                        }
                    }

                    //  如果上一条电梯完整且当前第一个为空，则停止读取
                    if (lastElevatorValid && elevatorRow.get(0).isEmpty()) {
                        break;
                    }

                    resultList.add(elevatorRow);
                }
            }
        }

        return resultList;
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue().trim();
    }
}
