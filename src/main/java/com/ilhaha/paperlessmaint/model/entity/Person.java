package com.ilhaha.paperlessmaint.model.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.annotation.TableField;

import java.io.Serializable;
import java.util.Date;

/**
 * @author ilhaha
 * @Create 2025/10/24 18:55
 */
@TableName("Persons")
public class Person implements Serializable {


    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long PersonId;

    @TableField("Name")
    private String Name;

    @TableField("IDCard")
    private String IDCard;

    @TableField("Sex")
    private Integer Sex;

    @TableField("Age")
    private Integer Age;

    @TableField("Email")
    private String Email;

    @TableField("EmailValidate")
    private Boolean EmailValidate;

    @TableField("PhoneNumber")
    private String PhoneNumber;

    @TableField("PhoneValidate")
    private Boolean PhoneValidate;

    @TableField("QQ")
    private String QQ;

    @TableField("IsActive")
    private Boolean isActive;

    @TableField("IsDeleted")
    private Boolean isDeleted;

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

    @TableField("APPId")
    private String AppId;

    @TableField("WebChat")
    private String WebChat;

    @TableField("WebChatOpenId")
    private String WebChatOpenId;

    @TableField("Birthday")
    private Date Birthday;

    @TableField("LicenceNumber")
    private String LicenceNumber;

    @TableField("SourceId")
    private Long SourceId;

    public Long getPersonId() {
        return PersonId;
    }

    public void setPersonId(Long personId) {
        PersonId = personId;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getIDCard() {
        return IDCard;
    }

    public void setIDCard(String IDCard) {
        this.IDCard = IDCard;
    }

    public Integer getSex() {
        return Sex;
    }

    public void setSex(Integer sex) {
        Sex = sex;
    }

    public Integer getAge() {
        return Age;
    }

    public void setAge(Integer age) {
        Age = age;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public Boolean getEmailValidate() {
        return EmailValidate;
    }

    public void setEmailValidate(Boolean emailValidate) {
        EmailValidate = emailValidate;
    }

    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public Boolean getPhoneValidate() {
        return PhoneValidate;
    }

    public void setPhoneValidate(Boolean phoneValidate) {
        PhoneValidate = phoneValidate;
    }

    public String getQQ() {
        return QQ;
    }

    public void setQQ(String QQ) {
        this.QQ = QQ;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Boolean getDeleted() {
        return isDeleted;
    }

    public void setDeleted(Boolean deleted) {
        isDeleted = deleted;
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

    public String getAppId() {
        return AppId;
    }

    public void setAppId(String appId) {
        AppId = appId;
    }

    public String getWebChat() {
        return WebChat;
    }

    public void setWebChat(String webChat) {
        WebChat = webChat;
    }

    public String getWebChatOpenId() {
        return WebChatOpenId;
    }

    public void setWebChatOpenId(String webChatOpenId) {
        WebChatOpenId = webChatOpenId;
    }

    public Date getBirthday() {
        return Birthday;
    }

    public void setBirthday(Date birthday) {
        Birthday = birthday;
    }

    public String getLicenceNumber() {
        return LicenceNumber;
    }

    public void setLicenceNumber(String licenceNumber) {
        LicenceNumber = licenceNumber;
    }

    public Long getSourceId() {
        return SourceId;
    }

    public void setSourceId(Long sourceId) {
        SourceId = sourceId;
    }

    @Override
    public String toString() {
        return "Person{" +
                "PersonId=" + PersonId +
                ", Name='" + Name + '\'' +
                ", IDCard='" + IDCard + '\'' +
                ", Sex=" + Sex +
                ", Age=" + Age +
                ", Email='" + Email + '\'' +
                ", EmailValidate=" + EmailValidate +
                ", PhoneNumber='" + PhoneNumber + '\'' +
                ", PhoneValidate=" + PhoneValidate +
                ", QQ='" + QQ + '\'' +
                ", isActive=" + isActive +
                ", isDeleted=" + isDeleted +
                ", DeleterUserId=" + DeleterUserId +
                ", DeletionTime=" + DeletionTime +
                ", LastModificationTime=" + LastModificationTime +
                ", LastModifierUserId=" + LastModifierUserId +
                ", CreationTime=" + CreationTime +
                ", CreatorUserId=" + CreatorUserId +
                ", AppId='" + AppId + '\'' +
                ", WebChat='" + WebChat + '\'' +
                ", WebChatOpenId='" + WebChatOpenId + '\'' +
                ", Birthday=" + Birthday +
                ", LicenceNumber='" + LicenceNumber + '\'' +
                ", SourceId=" + SourceId +
                '}';
    }
}
