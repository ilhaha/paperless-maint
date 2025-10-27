package com.ilhaha.paperlessmaint.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

/**
 * @author ilhaha
 * @Create 2025/10/24 19:01
 */

@TableName("Users")
public class User {


    @TableId(type = IdType.NONE)
    private Long PersonId;

    @TableField("UseName")
    private String UseName;

    @TableField("NickName")
    private String NickName;

    @TableField("UserPassword")
    private String UserPassword;

    @TableField("UserStatus")
    private Integer UserStatus;

    @TableField("UserType")
    private Integer UserType;

    @TableField("PCWebTheme")
    private String PCWebTheme;

    @TableField("PCWinFormTheme")
    private String PCWinFormTheme;

    @TableField("AndroidTheme")
    private String AndroidTheme;

    @TableField("IOSTheme")
    private String IOSTheme;

    @TableField("PasswordSalt")
    private String PasswordSalt;

    @TableField("ChangePWDOnNextLogin")
    private Boolean ChangePWDOnNextLogin;

    @TableField("IsRealIM")
    private Boolean IsRealIM;

    @TableField("sessioner_Id")
    private Long sessionerId;

    @TableField("LoginStatus")
    private Integer LoginStatus;

    @TableField("dtLoginStatusChange")
    private Date dtLoginStatusChange;

    @TableField("UserClass")
    private Integer UserClass;

    @TableField("SpecialPost")
    private Integer SpecialPost;

    public Long getPersonId() {
        return PersonId;
    }

    public void setPersonId(Long personId) {
        PersonId = personId;
    }

    public String getUseName() {
        return UseName;
    }

    public void setUseName(String useName) {
        UseName = useName;
    }

    public String getNickName() {
        return NickName;
    }

    public void setNickName(String nickName) {
        NickName = nickName;
    }

    public String getUserPassword() {
        return UserPassword;
    }

    public void setUserPassword(String userPassword) {
        UserPassword = userPassword;
    }

    public Integer getUserStatus() {
        return UserStatus;
    }

    public void setUserStatus(Integer userStatus) {
        UserStatus = userStatus;
    }

    public Integer getUserType() {
        return UserType;
    }

    public void setUserType(Integer userType) {
        UserType = userType;
    }

    public String getPCWebTheme() {
        return PCWebTheme;
    }

    public void setPCWebTheme(String PCWebTheme) {
        this.PCWebTheme = PCWebTheme;
    }

    public String getPCWinFormTheme() {
        return PCWinFormTheme;
    }

    public void setPCWinFormTheme(String PCWinFormTheme) {
        this.PCWinFormTheme = PCWinFormTheme;
    }

    public String getAndroidTheme() {
        return AndroidTheme;
    }

    public void setAndroidTheme(String androidTheme) {
        AndroidTheme = androidTheme;
    }

    public String getIOSTheme() {
        return IOSTheme;
    }

    public void setIOSTheme(String IOSTheme) {
        this.IOSTheme = IOSTheme;
    }

    public String getPasswordSalt() {
        return PasswordSalt;
    }

    public void setPasswordSalt(String passwordSalt) {
        PasswordSalt = passwordSalt;
    }

    public Boolean getChangePWDOnNextLogin() {
        return ChangePWDOnNextLogin;
    }

    public void setChangePWDOnNextLogin(Boolean changePWDOnNextLogin) {
        ChangePWDOnNextLogin = changePWDOnNextLogin;
    }

    public Boolean getRealIM() {
        return IsRealIM;
    }

    public void setRealIM(Boolean realIM) {
        IsRealIM = realIM;
    }

    public Long getSessionerId() {
        return sessionerId;
    }

    public void setSessionerId(Long sessionerId) {
        this.sessionerId = sessionerId;
    }

    public Integer getLoginStatus() {
        return LoginStatus;
    }

    public void setLoginStatus(Integer loginStatus) {
        LoginStatus = loginStatus;
    }

    public Date getDtLoginStatusChange() {
        return dtLoginStatusChange;
    }

    public void setDtLoginStatusChange(Date dtLoginStatusChange) {
        this.dtLoginStatusChange = dtLoginStatusChange;
    }

    public Integer getUserClass() {
        return UserClass;
    }

    public void setUserClass(Integer userClass) {
        UserClass = userClass;
    }

    public Integer getSpecialPost() {
        return SpecialPost;
    }

    public void setSpecialPost(Integer specialPost) {
        SpecialPost = specialPost;
    }

    @Override
    public String toString() {
        return "User{" +
                "PersonId=" + PersonId +
                ", UseName='" + UseName + '\'' +
                ", NickName='" + NickName + '\'' +
                ", UserPassword='" + UserPassword + '\'' +
                ", UserStatus=" + UserStatus +
                ", UserType=" + UserType +
                ", PCWebTheme='" + PCWebTheme + '\'' +
                ", PCWinFormTheme='" + PCWinFormTheme + '\'' +
                ", AndroidTheme='" + AndroidTheme + '\'' +
                ", IOSTheme='" + IOSTheme + '\'' +
                ", PasswordSalt='" + PasswordSalt + '\'' +
                ", ChangePWDOnNextLogin=" + ChangePWDOnNextLogin +
                ", IsRealIM=" + IsRealIM +
                ", sessionerId=" + sessionerId +
                ", LoginStatus=" + LoginStatus +
                ", dtLoginStatusChange=" + dtLoginStatusChange +
                ", UserClass=" + UserClass +
                ", SpecialPost=" + SpecialPost +
                '}';
    }
}
