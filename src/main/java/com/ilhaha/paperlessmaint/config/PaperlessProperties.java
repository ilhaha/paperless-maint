package com.ilhaha.paperlessmaint.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "paperless")
public class PaperlessProperties {

    /**
     * 平台id
     */
    private String appId;

    /**
     * 账号默认密码
     */
    private String password;

    /**
     * 密码盐值
     */
    private String passwordSalt;

    /**
     * 单位类型
     */
    private Integer organizationType;

    /**
     * 维保单位标识
     */
    private Integer mtOrgFunType;

    /**
     * 使用单位标识
     */
    private Integer useOrgFunType;

    /**
     * 制造单位标识
     */
    private Integer mfOrgFunType;

    /**
     * 用户分类
     */
    private Integer userClass;

    /**
     * 应急角色
     */
    private Integer specialPost;

    /**
     * 维保方式
     */
    private Long mtType;

    /**
     * 用户角色
     */
    private String roleId;

    /**
     * 应急救援码
     */
    private String emergencyRescueCode;


    public String getEmergencyRescueCode() {
        return emergencyRescueCode;
    }

    public void setEmergencyRescueCode(String emergencyRescueCode) {
        this.emergencyRescueCode = emergencyRescueCode;
    }

    public Long getMtType() {
        return mtType;
    }

    public void setMtType(Long mtType) {
        this.mtType = mtType;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordSalt() {
        return passwordSalt;
    }

    public void setPasswordSalt(String passwordSalt) {
        this.passwordSalt = passwordSalt;
    }

    public Integer getOrganizationType() {
        return organizationType;
    }

    public void setOrganizationType(Integer organizationType) {
        this.organizationType = organizationType;
    }

    public Integer getMtOrgFunType() {
        return mtOrgFunType;
    }

    public void setMtOrgFunType(Integer mtOrgFunType) {
        this.mtOrgFunType = mtOrgFunType;
    }

    public Integer getUseOrgFunType() {
        return useOrgFunType;
    }

    public void setUseOrgFunType(Integer useOrgFunType) {
        this.useOrgFunType = useOrgFunType;
    }

    public Integer getMfOrgFunType() {
        return mfOrgFunType;
    }

    public void setMfOrgFunType(Integer mfOrgFunType) {
        this.mfOrgFunType = mfOrgFunType;
    }

    public Integer getUserClass() {
        return userClass;
    }

    public void setUserClass(Integer userClass) {
        this.userClass = userClass;
    }

    public Integer getSpecialPost() {
        return specialPost;
    }

    public void setSpecialPost(Integer specialPost) {
        this.specialPost = specialPost;
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }
}
