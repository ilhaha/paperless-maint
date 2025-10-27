package com.ilhaha.paperlessmaint.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

@TableName("Organizations")
public class Organization implements Serializable {


    private static final long serialVersionUID = 1L;

    @TableId(value = "Id", type = IdType.AUTO)
    private Long id;

    @TableField("OrganizationCode")
    private String organizationCode;

    @TableField("OrganizationName")
    private String organizationName;

    @TableField("OrganizationShortName")
    private String organizationShortName;

    @TableField("OrganizationType")
    private Integer organizationType;

    @TableField("IsRegLega")
    private Boolean isRegLega;

    @TableField("ParentId")
    private Integer parentId;

    @TableField("Logo")
    private String logo;

    @TableField("Phone400")
    private String phone400;

    @TableField("QQ")
    private String qq;

    @TableField("WebSite")
    private String webSite;

    @TableField("Email")
    private String email;

    @TableField("SoftTitle")
    private String softTitle;

    @TableField("Copyright")
    private String copyright;

    @TableField("Description")
    private String description;

    @TableField("IsActive")
    private Boolean isActive;

    @TableField("IsDeleted")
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
    private Long creatorUserId;

    @TableField("ChinaAddressID")
    private Integer chinaAddressID;

    @TableField("PrivateAddress")
    private String privateAddress;

    @TableField("RegCode")
    private String regCode;

    @TableField("RegChinaAddressID")
    private Integer regChinaAddressID;

    @TableField("RegPrivateAddress")
    private String regPrivateAddress;

    @TableField("APPId")
    private String appId;

    @TableField("SoftLoginLogoURL")
    private String softLoginLogoURL;

    @TableField("SoftLogoURL")
    private String softLogoURL;


    @TableField("OrgFunType")
    private Integer orgFunType;

    @TableField("lng")
    private Double lng;

    @TableField("lat")
    private Double lat;

    @TableField("Postcode")
    private String postcode;

    @TableField("ManagementCode")
    private String managementCode;

    @TableField("SourceId")
    private Long sourceId;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrganizationCode() {
        return organizationCode;
    }

    public void setOrganizationCode(String organizationCode) {
        this.organizationCode = organizationCode;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getOrganizationShortName() {
        return organizationShortName;
    }

    public void setOrganizationShortName(String organizationShortName) {
        this.organizationShortName = organizationShortName;
    }

    public Integer getOrganizationType() {
        return organizationType;
    }

    public void setOrganizationType(Integer organizationType) {
        this.organizationType = organizationType;
    }

    public Boolean getRegLega() {
        return isRegLega;
    }

    public void setRegLega(Boolean regLega) {
        isRegLega = regLega;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getPhone400() {
        return phone400;
    }

    public void setPhone400(String phone400) {
        this.phone400 = phone400;
    }

    public String getQq() {
        return qq;
    }

    public void setQq(String qq) {
        this.qq = qq;
    }

    public String getWebSite() {
        return webSite;
    }

    public void setWebSite(String webSite) {
        this.webSite = webSite;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSoftTitle() {
        return softTitle;
    }

    public void setSoftTitle(String softTitle) {
        this.softTitle = softTitle;
    }

    public String getCopyright() {
        return copyright;
    }

    public void setCopyright(String copyright) {
        this.copyright = copyright;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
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
        return creatorUserId;
    }

    public void setCreatorUserId(Long creatorUserId) {
        this.creatorUserId = creatorUserId;
    }

    public Integer getChinaAddressID() {
        return chinaAddressID;
    }

    public void setChinaAddressID(Integer chinaAddressID) {
        this.chinaAddressID = chinaAddressID;
    }

    public String getPrivateAddress() {
        return privateAddress;
    }

    public void setPrivateAddress(String privateAddress) {
        this.privateAddress = privateAddress;
    }

    public String getRegCode() {
        return regCode;
    }

    public void setRegCode(String regCode) {
        this.regCode = regCode;
    }

    public Integer getRegChinaAddressID() {
        return regChinaAddressID;
    }

    public void setRegChinaAddressID(Integer regChinaAddressID) {
        this.regChinaAddressID = regChinaAddressID;
    }

    public String getRegPrivateAddress() {
        return regPrivateAddress;
    }

    public void setRegPrivateAddress(String regPrivateAddress) {
        this.regPrivateAddress = regPrivateAddress;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getSoftLoginLogoURL() {
        return softLoginLogoURL;
    }

    public void setSoftLoginLogoURL(String softLoginLogoURL) {
        this.softLoginLogoURL = softLoginLogoURL;
    }

    public String getSoftLogoURL() {
        return softLogoURL;
    }

    public void setSoftLogoURL(String softLogoURL) {
        this.softLogoURL = softLogoURL;
    }

    public Integer getOrgFunType() {
        return orgFunType;
    }

    public void setOrgFunType(Integer orgFunType) {
        this.orgFunType = orgFunType;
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

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public String getManagementCode() {
        return managementCode;
    }

    public void setManagementCode(String managementCode) {
        this.managementCode = managementCode;
    }

    public Long getSourceId() {
        return sourceId;
    }

    public void setSourceId(Long sourceId) {
        this.sourceId = sourceId;
    }


    @Override
    public String toString() {
        return "Organization{" +
                "id=" + id +
                ", organizationCode='" + organizationCode + '\'' +
                ", organizationName='" + organizationName + '\'' +
                ", organizationShortName='" + organizationShortName + '\'' +
                ", organizationType=" + organizationType +
                ", isRegLega=" + isRegLega +
                ", parentId=" + parentId +
                ", logo='" + logo + '\'' +
                ", phone400='" + phone400 + '\'' +
                ", qq='" + qq + '\'' +
                ", webSite='" + webSite + '\'' +
                ", email='" + email + '\'' +
                ", softTitle='" + softTitle + '\'' +
                ", copyright='" + copyright + '\'' +
                ", description='" + description + '\'' +
                ", isActive=" + isActive +
                ", IsDeleted=" + IsDeleted +
                ", DeleterUserId=" + DeleterUserId +
                ", DeletionTime=" + DeletionTime +
                ", LastModificationTime=" + LastModificationTime +
                ", LastModifierUserId=" + LastModifierUserId +
                ", CreationTime=" + CreationTime +
                ", creatorUserId=" + creatorUserId +
                ", chinaAddressID=" + chinaAddressID +
                ", privateAddress='" + privateAddress + '\'' +
                ", regCode='" + regCode + '\'' +
                ", regChinaAddressID=" + regChinaAddressID +
                ", regPrivateAddress='" + regPrivateAddress + '\'' +
                ", appId='" + appId + '\'' +
                ", softLoginLogoURL='" + softLoginLogoURL + '\'' +
                ", softLogoURL='" + softLogoURL + '\'' +
                ", orgFunType=" + orgFunType +
                ", lng=" + lng +
                ", lat=" + lat +
                ", postcode='" + postcode + '\'' +
                ", managementCode='" + managementCode + '\'' +
                ", sourceId=" + sourceId +
                '}';
    }
}
