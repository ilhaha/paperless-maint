package com.ilhaha.paperlessmaint.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;

/**
 * @author ilhaha
 * @Create 2025/10/25 16:33
 */
@TableName("Equipments")
public class Equipment {

    @TableId(value = "Equipment_Guid", type = IdType.NONE)
    private String EquipmentGuid;

    @TableField("EquipmentCode")
    private String EquipmentCode;

    @TableField("EquipmentName")
    private String EquipmentName;

    @TableField("Description")
    private String Description;

    @TableField("EquipmentType")
    private String EquipmentType;

    @TableField("IsActive")
    private Boolean IsActive;

    @TableLogic
    private Boolean IsDeleted;

    @TableField("DeleterUserId")
    private Long DeleterUserId;

    @TableField("DeletionTime")
    private Date DeletionTime;

    @TableField("LastModificationTime")
    private Date LastModificationTime;

    @TableField("LastModifierUserId")
    private Long LastModifierUserId;

    @TableField("CreationTime")
    private Date CreationTime;

    @TableField("CreatorUserId")
    private Long CreatorUserId;

    @TableField("Organization_Id")
    private String OrganizationId;

    @TableField("IsRealIM")
    private Boolean isRealIM;

    @TableField("SpecificationModel")
    private String SpecificationModel;

    @TableField("ManufacturingDate")
    private Date ManufacturingDate;

    @TableField("UseRegNumber")
    private String UseRegNumber;

    @TableField("ChinaAddressID")
    private Integer ChinaAddressID;

    @TableField("PrivateAddress")
    private String PrivateAddress;

    @TableField("InsDateTime")
    private Date InsDateTime;

    @TableField("EqipmentIoTStatus")
    private Integer EqipmentIoTStatus;

    @TableField("EquipmentStatus")
    private Integer EquipmentStatus;

    @TableField("EqipmentRegStatus")
    private Integer EqipmentRegStatus;

    @TableField("OutFactryNumber")
    private String OutFactryNumber;

    @TableField("BigChangDT")
    private Date BigChangDT;

    @TableField("UseInnerNumber")
    private String UseInnerNumber;

    @TableField("MTType")
    private Long MTType;

    @TableField("APPId")
    private String APPId;

    @TableField("lng")
    private Double lng;

    @TableField("lat")
    private Double lat;

    @TableField("UsePlace")
    private Integer UsePlace;

    @TableField("sessioner_Id")
    private Long sessionerId;

    @TableField("ConstructionOrg_Id")
    private Long ConstructionOrgId;

    @TableField("EleMTOrg_Id")
    private Long EleMTOrgId;

    @TableField("EleTestOrg_Id")
    private Long EleTestOrgId;

    @TableField("EleUseOrg_Id")
    private Long EleUseOrgId;

    @TableField("InstallOrg_Id")
    private Long InstallOrgId;

    @TableField("ManufacturingOrg_Id")
    private Long manufacturingOrgId;

    @TableField("MTLeader_Id")
    private Long mtLeaderId;

    @TableField("ProductBrand_Id")
    private Long productBrandId;

    @TableField("RightOrg_Id")
    private Long RightOrgId;

    @TableField("UseDateTime")
    private Date UseDateTime;

    @TableField("ManufacturingUnit")
    private String ManufacturingUnit;

    @TableField("ManufacturingUnitId")
    private Long ManufacturingUnitId;

    @TableField("ProductNumber")
    private String ProductNumber;

    @TableField("ConstructionUnit")
    private String ConstructionUnit;

    @TableField("ConstructionUnitId")
    private Long ConstructionUnitId;

    @TableField("CuLNumber")
    private String CULNumber;

    @TableField("RightUnitId")
    private Long RightUnitId;

    @TableField("RightUnit")
    private String RightUnit;

    @TableField("InsUnitId")
    private Long insUnitId;

    @TableField("InsUnit")
    private String insUnit;

    @TableField("BrandName")
    private String BrandName;

    @TableField("MTLeader2_Id")
    private Long mtLeader2Id;

    @TableField("EleRegulatorOrg_Id")
    private Long eleRegulatorOrgId;

    @TableField("SignCode")
    private String signCode;

    @TableField("UseCard")
    private String UseCard;

    @TableField("IsInsAdd")
    private Boolean isInsAdd;

    @TableField("RegDate")
    private String  RegDate;

    @TableField("LastPatrolTime")
    private Date LastPatrolTime;

    @TableField("LastMT")
    private Date LastMT;

    @TableField("NextMTDate")
    private Date NextMTDate;

    @TableField("MTFrom")
    private String  mtFrom;

    public String getEquipmentGuid() {
        return EquipmentGuid;
    }

    public void setEquipmentGuid(String equipmentGuid) {
        EquipmentGuid = equipmentGuid;
    }

    public String getEquipmentCode() {
        return EquipmentCode;
    }

    public void setEquipmentCode(String equipmentCode) {
        EquipmentCode = equipmentCode;
    }

    public String getEquipmentName() {
        return EquipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        EquipmentName = equipmentName;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getEquipmentType() {
        return EquipmentType;
    }

    public void setEquipmentType(String equipmentType) {
        EquipmentType = equipmentType;
    }

    public Boolean getActive() {
        return IsActive;
    }

    public void setActive(Boolean active) {
        IsActive = active;
    }

    public Boolean getDeleted() {
        return IsDeleted;
    }

    public void setDeleted(Boolean deleted) {
        IsDeleted = deleted;
    }

    public Long getDeleterUserId() {
        return DeleterUserId;
    }

    public void setDeleterUserId(Long deleterUserId) {
        DeleterUserId = deleterUserId;
    }

    public Date getDeletionTime() {
        return DeletionTime;
    }

    public void setDeletionTime(Date deletionTime) {
        DeletionTime = deletionTime;
    }

    public Date getLastModificationTime() {
        return LastModificationTime;
    }

    public void setLastModificationTime(Date lastModificationTime) {
        LastModificationTime = lastModificationTime;
    }

    public Long getLastModifierUserId() {
        return LastModifierUserId;
    }

    public void setLastModifierUserId(Long lastModifierUserId) {
        LastModifierUserId = lastModifierUserId;
    }

    public Date getCreationTime() {
        return CreationTime;
    }

    public void setCreationTime(Date creationTime) {
        CreationTime = creationTime;
    }

    public Long getCreatorUserId() {
        return CreatorUserId;
    }

    public void setCreatorUserId(Long creatorUserId) {
        CreatorUserId = creatorUserId;
    }

    public String getOrganizationId() {
        return OrganizationId;
    }

    public void setOrganizationId(String organizationId) {
        OrganizationId = organizationId;
    }

    public Boolean getRealIM() {
        return isRealIM;
    }

    public void setRealIM(Boolean realIM) {
        isRealIM = realIM;
    }

    public String getSpecificationModel() {
        return SpecificationModel;
    }

    public void setSpecificationModel(String specificationModel) {
        SpecificationModel = specificationModel;
    }

    public Date getManufacturingDate() {
        return ManufacturingDate;
    }

    public void setManufacturingDate(Date manufacturingDate) {
        ManufacturingDate = manufacturingDate;
    }

    public String getUseRegNumber() {
        return UseRegNumber;
    }

    public void setUseRegNumber(String useRegNumber) {
        UseRegNumber = useRegNumber;
    }

    public Integer getChinaAddressID() {
        return ChinaAddressID;
    }

    public void setChinaAddressID(Integer chinaAddressID) {
        ChinaAddressID = chinaAddressID;
    }

    public String getPrivateAddress() {
        return PrivateAddress;
    }

    public void setPrivateAddress(String privateAddress) {
        PrivateAddress = privateAddress;
    }

    public Date getInsDateTime() {
        return InsDateTime;
    }

    public void setInsDateTime(Date insDateTime) {
        InsDateTime = insDateTime;
    }

    public Integer getEqipmentIoTStatus() {
        return EqipmentIoTStatus;
    }

    public void setEqipmentIoTStatus(Integer eqipmentIoTStatus) {
        EqipmentIoTStatus = eqipmentIoTStatus;
    }

    public Integer getEquipmentStatus() {
        return EquipmentStatus;
    }

    public void setEquipmentStatus(Integer equipmentStatus) {
        EquipmentStatus = equipmentStatus;
    }

    public Integer getEqipmentRegStatus() {
        return EqipmentRegStatus;
    }

    public void setEqipmentRegStatus(Integer eqipmentRegStatus) {
        EqipmentRegStatus = eqipmentRegStatus;
    }

    public String getOutFactryNumber() {
        return OutFactryNumber;
    }

    public void setOutFactryNumber(String outFactryNumber) {
        OutFactryNumber = outFactryNumber;
    }

    public Date getBigChangDT() {
        return BigChangDT;
    }

    public void setBigChangDT(Date bigChangDT) {
        BigChangDT = bigChangDT;
    }

    public String getUseInnerNumber() {
        return UseInnerNumber;
    }

    public void setUseInnerNumber(String useInnerNumber) {
        UseInnerNumber = useInnerNumber;
    }

    public Long getMTType() {
        return MTType;
    }

    public void setMTType(Long MTType) {
        this.MTType = MTType;
    }

    public String getAPPId() {
        return APPId;
    }

    public void setAPPId(String APPId) {
        this.APPId = APPId;
    }

    public Double getLng() {
        return lng;
    }

    public void setLng(Double lng) {
        this.lng = lng;
    }

    public Double getLat() {
        return lat;
    }

    public void setLat(Double lat) {
        this.lat = lat;
    }

    public Integer getUsePlace() {
        return UsePlace;
    }

    public void setUsePlace(Integer usePlace) {
        UsePlace = usePlace;
    }

    public Long getSessionerId() {
        return sessionerId;
    }

    public void setSessionerId(Long sessionerId) {
        this.sessionerId = sessionerId;
    }

    public Long getConstructionOrgId() {
        return ConstructionOrgId;
    }

    public void setConstructionOrgId(Long constructionOrgId) {
        ConstructionOrgId = constructionOrgId;
    }

    public Long getEleMTOrgId() {
        return EleMTOrgId;
    }

    public void setEleMTOrgId(Long eleMTOrgId) {
        EleMTOrgId = eleMTOrgId;
    }

    public Long getEleTestOrgId() {
        return EleTestOrgId;
    }

    public void setEleTestOrgId(Long eleTestOrgId) {
        EleTestOrgId = eleTestOrgId;
    }

    public Long getEleUseOrgId() {
        return EleUseOrgId;
    }

    public void setEleUseOrgId(Long eleUseOrgId) {
        EleUseOrgId = eleUseOrgId;
    }

    public Long getInstallOrgId() {
        return InstallOrgId;
    }

    public void setInstallOrgId(Long installOrgId) {
        InstallOrgId = installOrgId;
    }

    public Long getManufacturingOrgId() {
        return manufacturingOrgId;
    }

    public void setManufacturingOrgId(Long manufacturingOrgId) {
        this.manufacturingOrgId = manufacturingOrgId;
    }

    public Long getMtLeaderId() {
        return mtLeaderId;
    }

    public void setMtLeaderId(Long mtLeaderId) {
        this.mtLeaderId = mtLeaderId;
    }

    public Long getProductBrandId() {
        return productBrandId;
    }

    public void setProductBrandId(Long productBrandId) {
        this.productBrandId = productBrandId;
    }

    public Long getRightOrgId() {
        return RightOrgId;
    }

    public void setRightOrgId(Long rightOrgId) {
        RightOrgId = rightOrgId;
    }

    public Date getUseDateTime() {
        return UseDateTime;
    }

    public void setUseDateTime(Date useDateTime) {
        UseDateTime = useDateTime;
    }

    public String getManufacturingUnit() {
        return ManufacturingUnit;
    }

    public void setManufacturingUnit(String manufacturingUnit) {
        ManufacturingUnit = manufacturingUnit;
    }

    public Long getManufacturingUnitId() {
        return ManufacturingUnitId;
    }

    public void setManufacturingUnitId(Long manufacturingUnitId) {
        ManufacturingUnitId = manufacturingUnitId;
    }

    public String getProductNumber() {
        return ProductNumber;
    }

    public void setProductNumber(String productNumber) {
        ProductNumber = productNumber;
    }

    public String getConstructionUnit() {
        return ConstructionUnit;
    }

    public void setConstructionUnit(String constructionUnit) {
        ConstructionUnit = constructionUnit;
    }

    public Long getConstructionUnitId() {
        return ConstructionUnitId;
    }

    public void setConstructionUnitId(Long constructionUnitId) {
        ConstructionUnitId = constructionUnitId;
    }

    public String getCULNumber() {
        return CULNumber;
    }

    public void setCULNumber(String CULNumber) {
        this.CULNumber = CULNumber;
    }

    public Long getRightUnitId() {
        return RightUnitId;
    }

    public void setRightUnitId(Long rightUnitId) {
        RightUnitId = rightUnitId;
    }

    public String getRightUnit() {
        return RightUnit;
    }

    public void setRightUnit(String rightUnit) {
        RightUnit = rightUnit;
    }

    public Long getInsUnitId() {
        return insUnitId;
    }

    public void setInsUnitId(Long insUnitId) {
        this.insUnitId = insUnitId;
    }

    public String getInsUnit() {
        return insUnit;
    }

    public void setInsUnit(String insUnit) {
        this.insUnit = insUnit;
    }

    public String getBrandName() {
        return BrandName;
    }

    public void setBrandName(String brandName) {
        BrandName = brandName;
    }

    public Long getMtLeader2Id() {
        return mtLeader2Id;
    }

    public void setMtLeader2Id(Long mtLeader2Id) {
        this.mtLeader2Id = mtLeader2Id;
    }

    public Long getEleRegulatorOrgId() {
        return eleRegulatorOrgId;
    }

    public void setEleRegulatorOrgId(Long eleRegulatorOrgId) {
        this.eleRegulatorOrgId = eleRegulatorOrgId;
    }

    public String getSignCode() {
        return signCode;
    }

    public void setSignCode(String signCode) {
        this.signCode = signCode;
    }

    public String getUseCard() {
        return UseCard;
    }

    public void setUseCard(String useCard) {
        UseCard = useCard;
    }

    public Boolean getInsAdd() {
        return isInsAdd;
    }

    public void setInsAdd(Boolean insAdd) {
        isInsAdd = insAdd;
    }

    public String getRegDate() {
        return RegDate;
    }

    public void setRegDate(String regDate) {
        RegDate = regDate;
    }

    public Date getLastPatrolTime() {
        return LastPatrolTime;
    }

    public void setLastPatrolTime(Date lastPatrolTime) {
        LastPatrolTime = lastPatrolTime;
    }

    public Date getLastMT() {
        return LastMT;
    }

    public void setLastMT(Date lastMT) {
        LastMT = lastMT;
    }

    public Date getNextMTDate() {
        return NextMTDate;
    }

    public void setNextMTDate(Date nextMTDate) {
        NextMTDate = nextMTDate;
    }

    public String getMtFrom() {
        return mtFrom;
    }

    public void setMtFrom(String mtFrom) {
        this.mtFrom = mtFrom;
    }

    @Override
    public String toString() {
        return "Equipment{" +
                "EquipmentGuid='" + EquipmentGuid + '\'' +
                ", EquipmentCode='" + EquipmentCode + '\'' +
                ", EquipmentName='" + EquipmentName + '\'' +
                ", Description='" + Description + '\'' +
                ", EquipmentType='" + EquipmentType + '\'' +
                ", IsActive=" + IsActive +
                ", IsDeleted=" + IsDeleted +
                ", DeleterUserId=" + DeleterUserId +
                ", DeletionTime=" + DeletionTime +
                ", LastModificationTime=" + LastModificationTime +
                ", LastModifierUserId=" + LastModifierUserId +
                ", CreationTime=" + CreationTime +
                ", CreatorUserId=" + CreatorUserId +
                ", OrganizationId='" + OrganizationId + '\'' +
                ", isRealIM=" + isRealIM +
                ", SpecificationModel='" + SpecificationModel + '\'' +
                ", ManufacturingDate=" + ManufacturingDate +
                ", UseRegNumber='" + UseRegNumber + '\'' +
                ", ChinaAddressID=" + ChinaAddressID +
                ", PrivateAddress='" + PrivateAddress + '\'' +
                ", InsDateTime=" + InsDateTime +
                ", EqipmentIoTStatus=" + EqipmentIoTStatus +
                ", EquipmentStatus=" + EquipmentStatus +
                ", EqipmentRegStatus=" + EqipmentRegStatus +
                ", OutFactryNumber='" + OutFactryNumber + '\'' +
                ", BigChangDT=" + BigChangDT +
                ", UseInnerNumber='" + UseInnerNumber + '\'' +
                ", MTType=" + MTType +
                ", APPId='" + APPId + '\'' +
                ", lng=" + lng +
                ", lat=" + lat +
                ", UsePlace=" + UsePlace +
                ", sessionerId=" + sessionerId +
                ", ConstructionOrgId=" + ConstructionOrgId +
                ", EleMTOrgId=" + EleMTOrgId +
                ", EleTestOrgId=" + EleTestOrgId +
                ", EleUseOrgId=" + EleUseOrgId +
                ", InstallOrgId=" + InstallOrgId +
                ", manufacturingOrgId=" + manufacturingOrgId +
                ", mtLeaderId=" + mtLeaderId +
                ", productBrandId=" + productBrandId +
                ", RightOrgId=" + RightOrgId +
                ", UseDateTime=" + UseDateTime +
                ", ManufacturingUnit='" + ManufacturingUnit + '\'' +
                ", ManufacturingUnitId=" + ManufacturingUnitId +
                ", ProductNumber='" + ProductNumber + '\'' +
                ", ConstructionUnit='" + ConstructionUnit + '\'' +
                ", ConstructionUnitId=" + ConstructionUnitId +
                ", CULNumber='" + CULNumber + '\'' +
                ", RightUnitId=" + RightUnitId +
                ", RightUnit='" + RightUnit + '\'' +
                ", insUnitId=" + insUnitId +
                ", insUnit='" + insUnit + '\'' +
                ", BrandName='" + BrandName + '\'' +
                ", mtLeader2Id=" + mtLeader2Id +
                ", eleRegulatorOrgId=" + eleRegulatorOrgId +
                ", signCode='" + signCode + '\'' +
                ", UseCard='" + UseCard + '\'' +
                ", isInsAdd=" + isInsAdd +
                ", RegDate='" + RegDate + '\'' +
                ", LastPatrolTime=" + LastPatrolTime +
                ", LastMT=" + LastMT +
                ", NextMTDate=" + NextMTDate +
                ", mtFrom='" + mtFrom + '\'' +
                '}';
    }
}
