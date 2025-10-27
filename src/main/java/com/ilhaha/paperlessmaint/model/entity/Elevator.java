package com.ilhaha.paperlessmaint.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author ilhaha
 * @Create 2025/10/25 16:23
 */
@TableName("Elevators")
public class Elevator {

    @TableId(value = "Equipment_Guid",type = IdType.NONE)
    private String EquipmentGuid;

    @TableField("ElePhoneNumber")
    private String ElePhoneNumber;

    @TableField("LayerNumber")
    private Integer LayerNumber;

    @TableField("StationNumber")
    private Integer StationNumber;

    @TableField("DoorNumber")
    private Integer DoorNumber;

    @TableField("RatedSpeed")
    private BigDecimal RatedSpeed;

    @TableField("RatedLoad")
    private BigDecimal RatedLoad;

    @TableField("ElePowerType")
    private Integer ElePowerType;

    @TableField("EleUseRegStatus")
    private Integer EleUseRegStatus;

    @TableField("EleMTResult")
    private Integer EleMTResult;

    @TableField("EleTestRequest")
    private Integer EleTestRequest;

    @TableField("EquipmentOperType")
    private Integer EquipmentOperType;

    @TableField("IsEmPreTest")
    private Boolean IsEmPreTest;

    @TableField("EmPreTestNumber")
    private Integer EmPreTestNumber;

    @TableField("ELeMTType")
    private String ELeMTType;

    @TableField("TractionWheelRadius")
    private BigDecimal TractionWheelRadius;

    @TableField("OnGroundLayerNumber")
    private Integer OnGroundLayerNumber;

    @TableField("UndergroundLayerNumber")
    private Integer UndergroundLayerNumber;

    @TableField("LayerHeight")
    private BigDecimal LayerHeight;

    @TableField("EleEMCode")
    private String EleEMCode;

    @TableField("HaveZeroLayper")
    private Boolean HaveZeroLayper;

    @TableField("EleControlType")
    private Integer EleControlType;

    @TableField("HaveMonitoringHardware")
    private Boolean HaveMonitoringHardware;

    @TableField("PClient_Id")
    private String PclientId;

    @TableField("SCMClient_Id")
    private String SCMclientId;

    @TableField("SurveyDate")
    private Date SurveyDate;

    @TableField("NextSurveyDate")
    private Date NextSurveyDate;

    @TableField("VideoNumber")
    private Long VideoNumber;

    @TableField("LiftingHeight")
    private BigDecimal LiftingHeight;

    @TableField("SpeedDate")
    private Date SpeedDate;

    @TableField("NextSpeedDate")
    private Date NextSpeedDate;

    @TableField("TestDate")
    private Date TestDate;

    @TableField("NextTestDate")
    private Date NextTestDate;

    @TableField("MagnetNo")
    private Integer MagnetNo;

    @TableField("LightSensillum")
    private Integer LightSensillum;

    @TableField("LiveType")
    private Integer LiveType;

    @TableField("SerialNo")
    private String SerialNo;

    @TableField("SerialStr")
    private String SerialStr;

    @TableField("SingNo")
    private String SingNo;

    @TableField("VoidTime")
    private String VoidTime;

    @TableField("SerialType")
    private Boolean SerialType;

    @TableField("baseStationNumber")
    private Integer baseStationNumber;

    @TableField("StopNumber")
    private String StopNumber;

    @TableField("Install_Id")
    private Long InstallId;

    @TableField("TryInstall_Id")
    private Long TryInstallId;

    @TableField("InformUsers_Id")
    private Long InformUsersId;

    @TableField("CascadeWidth")
    private BigDecimal CascadeWidth;

    @TableField("CascadeSpeed")
    private BigDecimal CascadeSpeed;

    @TableField("TiltAngle")
    private BigDecimal TiltAngle;

    @TableField("TransCapacity")
    private Integer TransCapacity;

    @TableField("HostPower")
    private Integer HostPower;

    @TableField("HostType")
    private String HostType;


    public String getEquipmentGuid() {
        return EquipmentGuid;
    }

    public void setEquipmentGuid(String equipmentGuid) {
        EquipmentGuid = equipmentGuid;
    }

    public String getElePhoneNumber() {
        return ElePhoneNumber;
    }

    public void setElePhoneNumber(String elePhoneNumber) {
        ElePhoneNumber = elePhoneNumber;
    }

    public Integer getLayerNumber() {
        return LayerNumber;
    }

    public void setLayerNumber(Integer layerNumber) {
        LayerNumber = layerNumber;
    }

    public Integer getStationNumber() {
        return StationNumber;
    }

    public void setStationNumber(Integer stationNumber) {
        StationNumber = stationNumber;
    }

    public Integer getDoorNumber() {
        return DoorNumber;
    }

    public void setDoorNumber(Integer doorNumber) {
        DoorNumber = doorNumber;
    }

    public BigDecimal getRatedSpeed() {
        return RatedSpeed;
    }

    public void setRatedSpeed(BigDecimal ratedSpeed) {
        RatedSpeed = ratedSpeed;
    }

    public BigDecimal getRatedLoad() {
        return RatedLoad;
    }

    public void setRatedLoad(BigDecimal ratedLoad) {
        RatedLoad = ratedLoad;
    }

    public Integer getElePowerType() {
        return ElePowerType;
    }

    public void setElePowerType(Integer elePowerType) {
        ElePowerType = elePowerType;
    }

    public Integer getEleUseRegStatus() {
        return EleUseRegStatus;
    }

    public void setEleUseRegStatus(Integer eleUseRegStatus) {
        EleUseRegStatus = eleUseRegStatus;
    }

    public Integer getEleMTResult() {
        return EleMTResult;
    }

    public void setEleMTResult(Integer eleMTResult) {
        EleMTResult = eleMTResult;
    }

    public Integer getEleTestRequest() {
        return EleTestRequest;
    }

    public void setEleTestRequest(Integer eleTestRequest) {
        EleTestRequest = eleTestRequest;
    }

    public Integer getEquipmentOperType() {
        return EquipmentOperType;
    }

    public void setEquipmentOperType(Integer equipmentOperType) {
        EquipmentOperType = equipmentOperType;
    }

    public Boolean getEmPreTest() {
        return IsEmPreTest;
    }

    public void setEmPreTest(Boolean emPreTest) {
        IsEmPreTest = emPreTest;
    }

    public Integer getEmPreTestNumber() {
        return EmPreTestNumber;
    }

    public void setEmPreTestNumber(Integer emPreTestNumber) {
        EmPreTestNumber = emPreTestNumber;
    }

    public String getELeMTType() {
        return ELeMTType;
    }

    public void setELeMTType(String ELeMTType) {
        this.ELeMTType = ELeMTType;
    }

    public BigDecimal getTractionWheelRadius() {
        return TractionWheelRadius;
    }

    public void setTractionWheelRadius(BigDecimal tractionWheelRadius) {
        TractionWheelRadius = tractionWheelRadius;
    }

    public Integer getOnGroundLayerNumber() {
        return OnGroundLayerNumber;
    }

    public void setOnGroundLayerNumber(Integer onGroundLayerNumber) {
        OnGroundLayerNumber = onGroundLayerNumber;
    }

    public Integer getUndergroundLayerNumber() {
        return UndergroundLayerNumber;
    }

    public void setUndergroundLayerNumber(Integer undergroundLayerNumber) {
        UndergroundLayerNumber = undergroundLayerNumber;
    }

    public BigDecimal getLayerHeight() {
        return LayerHeight;
    }

    public void setLayerHeight(BigDecimal layerHeight) {
        LayerHeight = layerHeight;
    }

    public String getEleEMCode() {
        return EleEMCode;
    }

    public void setEleEMCode(String eleEMCode) {
        EleEMCode = eleEMCode;
    }

    public Boolean getHaveZeroLayper() {
        return HaveZeroLayper;
    }

    public void setHaveZeroLayper(Boolean haveZeroLayper) {
        HaveZeroLayper = haveZeroLayper;
    }

    public Integer getEleControlType() {
        return EleControlType;
    }

    public void setEleControlType(Integer eleControlType) {
        EleControlType = eleControlType;
    }

    public Boolean getHaveMonitoringHardware() {
        return HaveMonitoringHardware;
    }

    public void setHaveMonitoringHardware(Boolean haveMonitoringHardware) {
        HaveMonitoringHardware = haveMonitoringHardware;
    }

    public String getPclientId() {
        return PclientId;
    }

    public void setPclientId(String pclientId) {
        PclientId = pclientId;
    }

    public String getSCMclientId() {
        return SCMclientId;
    }

    public void setSCMclientId(String SCMclientId) {
        this.SCMclientId = SCMclientId;
    }

    public Date getSurveyDate() {
        return SurveyDate;
    }

    public void setSurveyDate(Date surveyDate) {
        SurveyDate = surveyDate;
    }

    public Date getNextSurveyDate() {
        return NextSurveyDate;
    }

    public void setNextSurveyDate(Date nextSurveyDate) {
        NextSurveyDate = nextSurveyDate;
    }

    public Long getVideoNumber() {
        return VideoNumber;
    }

    public void setVideoNumber(Long videoNumber) {
        VideoNumber = videoNumber;
    }

    public BigDecimal getLiftingHeight() {
        return LiftingHeight;
    }

    public void setLiftingHeight(BigDecimal liftingHeight) {
        LiftingHeight = liftingHeight;
    }

    public Date getSpeedDate() {
        return SpeedDate;
    }

    public void setSpeedDate(Date speedDate) {
        SpeedDate = speedDate;
    }

    public Date getNextSpeedDate() {
        return NextSpeedDate;
    }

    public void setNextSpeedDate(Date nextSpeedDate) {
        NextSpeedDate = nextSpeedDate;
    }

    public Date getTestDate() {
        return TestDate;
    }

    public void setTestDate(Date testDate) {
        TestDate = testDate;
    }

    public Date getNextTestDate() {
        return NextTestDate;
    }

    public void setNextTestDate(Date nextTestDate) {
        NextTestDate = nextTestDate;
    }

    public Integer getMagnetNo() {
        return MagnetNo;
    }

    public void setMagnetNo(Integer magnetNo) {
        MagnetNo = magnetNo;
    }

    public Integer getLightSensillum() {
        return LightSensillum;
    }

    public void setLightSensillum(Integer lightSensillum) {
        LightSensillum = lightSensillum;
    }

    public Integer getLiveType() {
        return LiveType;
    }

    public void setLiveType(Integer liveType) {
        LiveType = liveType;
    }

    public String getSerialNo() {
        return SerialNo;
    }

    public void setSerialNo(String serialNo) {
        SerialNo = serialNo;
    }

    public String getSerialStr() {
        return SerialStr;
    }

    public void setSerialStr(String serialStr) {
        SerialStr = serialStr;
    }

    public String getSingNo() {
        return SingNo;
    }

    public void setSingNo(String singNo) {
        SingNo = singNo;
    }

    public String getVoidTime() {
        return VoidTime;
    }

    public void setVoidTime(String voidTime) {
        VoidTime = voidTime;
    }

    public Boolean getSerialType() {
        return SerialType;
    }

    public void setSerialType(Boolean serialType) {
        SerialType = serialType;
    }

    public Integer getBaseStationNumber() {
        return baseStationNumber;
    }

    public void setBaseStationNumber(Integer baseStationNumber) {
        this.baseStationNumber = baseStationNumber;
    }

    public String getStopNumber() {
        return StopNumber;
    }

    public void setStopNumber(String stopNumber) {
        StopNumber = stopNumber;
    }

    public Long getInstallId() {
        return InstallId;
    }

    public void setInstallId(Long installId) {
        InstallId = installId;
    }

    public Long getTryInstallId() {
        return TryInstallId;
    }

    public void setTryInstallId(Long tryInstallId) {
        TryInstallId = tryInstallId;
    }

    public Long getInformUsersId() {
        return InformUsersId;
    }

    public void setInformUsersId(Long informUsersId) {
        InformUsersId = informUsersId;
    }

    public BigDecimal getCascadeWidth() {
        return CascadeWidth;
    }

    public void setCascadeWidth(BigDecimal cascadeWidth) {
        CascadeWidth = cascadeWidth;
    }

    public BigDecimal getCascadeSpeed() {
        return CascadeSpeed;
    }

    public void setCascadeSpeed(BigDecimal cascadeSpeed) {
        CascadeSpeed = cascadeSpeed;
    }

    public BigDecimal getTiltAngle() {
        return TiltAngle;
    }

    public void setTiltAngle(BigDecimal tiltAngle) {
        TiltAngle = tiltAngle;
    }

    public Integer getTransCapacity() {
        return TransCapacity;
    }

    public void setTransCapacity(Integer transCapacity) {
        TransCapacity = transCapacity;
    }

    public Integer getHostPower() {
        return HostPower;
    }

    public void setHostPower(Integer hostPower) {
        HostPower = hostPower;
    }

    public String getHostType() {
        return HostType;
    }

    public void setHostType(String hostType) {
        HostType = hostType;
    }

    @Override
    public String toString() {
        return "Elevator{" +
                "EquipmentGuid='" + EquipmentGuid + '\'' +
                ", ElePhoneNumber='" + ElePhoneNumber + '\'' +
                ", LayerNumber=" + LayerNumber +
                ", StationNumber=" + StationNumber +
                ", DoorNumber=" + DoorNumber +
                ", RatedSpeed=" + RatedSpeed +
                ", RatedLoad=" + RatedLoad +
                ", ElePowerType=" + ElePowerType +
                ", EleUseRegStatus=" + EleUseRegStatus +
                ", EleMTResult=" + EleMTResult +
                ", EleTestRequest=" + EleTestRequest +
                ", EquipmentOperType=" + EquipmentOperType +
                ", IsEmPreTest=" + IsEmPreTest +
                ", EmPreTestNumber=" + EmPreTestNumber +
                ", ELeMTType='" + ELeMTType + '\'' +
                ", TractionWheelRadius=" + TractionWheelRadius +
                ", OnGroundLayerNumber=" + OnGroundLayerNumber +
                ", UndergroundLayerNumber=" + UndergroundLayerNumber +
                ", LayerHeight=" + LayerHeight +
                ", EleEMCode='" + EleEMCode + '\'' +
                ", HaveZeroLayper=" + HaveZeroLayper +
                ", EleControlType=" + EleControlType +
                ", HaveMonitoringHardware=" + HaveMonitoringHardware +
                ", PclientId='" + PclientId + '\'' +
                ", SCMclientId='" + SCMclientId + '\'' +
                ", SurveyDate=" + SurveyDate +
                ", NextSurveyDate=" + NextSurveyDate +
                ", VideoNumber=" + VideoNumber +
                ", LiftingHeight=" + LiftingHeight +
                ", SpeedDate=" + SpeedDate +
                ", NextSpeedDate=" + NextSpeedDate +
                ", TestDate=" + TestDate +
                ", NextTestDate=" + NextTestDate +
                ", MagnetNo=" + MagnetNo +
                ", LightSensillum=" + LightSensillum +
                ", LiveType=" + LiveType +
                ", SerialNo='" + SerialNo + '\'' +
                ", SerialStr='" + SerialStr + '\'' +
                ", SingNo='" + SingNo + '\'' +
                ", VoidTime='" + VoidTime + '\'' +
                ", SerialType=" + SerialType +
                ", baseStationNumber=" + baseStationNumber +
                ", StopNumber='" + StopNumber + '\'' +
                ", InstallId=" + InstallId +
                ", TryInstallId=" + TryInstallId +
                ", InformUsersId=" + InformUsersId +
                ", CascadeWidth=" + CascadeWidth +
                ", CascadeSpeed=" + CascadeSpeed +
                ", TiltAngle=" + TiltAngle +
                ", TransCapacity=" + TransCapacity +
                ", HostPower=" + HostPower +
                ", HostType='" + HostType + '\'' +
                '}';
    }
}
