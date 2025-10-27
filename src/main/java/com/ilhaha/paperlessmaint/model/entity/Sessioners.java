package com.ilhaha.paperlessmaint.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

/**
 * @author ilhaha
 * @Create 2025/10/24 19:10
 */
@TableName("Sessioners")
public class Sessioners {

    @TableId(type = IdType.AUTO)
    private Long SessionerId;

    @TableField("SessionerCode")
    private String SessionerCode;

    @TableField("SessionerName")
    private String SessionerName;

    @TableField("SessionerType")
    private Integer SessionerType;

    @TableField("HeadIcon")
    private String HeadIcon;

    @TableField("SessionerTheme")
    private String SessionerTheme;

    @TableField("LastSessionStatus")
    private Integer LastSessionStatus;

    @TableField("Description")
    private String Description;

    @TableField("RIMID")
    private String RIMID;

    @TableField("SessionConnectionID")
    private String SessionConnectionID;

    @TableField("IsActive")
    private Boolean IsActive;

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
    private Long CreatorUserId;

    public Long getSessionerId() {
        return SessionerId;
    }

    public void setSessionerId(Long sessionerId) {
        SessionerId = sessionerId;
    }

    public String getSessionerCode() {
        return SessionerCode;
    }

    public void setSessionerCode(String sessionerCode) {
        SessionerCode = sessionerCode;
    }

    public String getSessionerName() {
        return SessionerName;
    }

    public void setSessionerName(String sessionerName) {
        SessionerName = sessionerName;
    }

    public Integer getSessionerType() {
        return SessionerType;
    }

    public void setSessionerType(Integer sessionerType) {
        SessionerType = sessionerType;
    }

    public String getHeadIcon() {
        return HeadIcon;
    }

    public void setHeadIcon(String headIcon) {
        HeadIcon = headIcon;
    }

    public String getSessionerTheme() {
        return SessionerTheme;
    }

    public void setSessionerTheme(String sessionerTheme) {
        SessionerTheme = sessionerTheme;
    }

    public Integer getLastSessionStatus() {
        return LastSessionStatus;
    }

    public void setLastSessionStatus(Integer lastSessionStatus) {
        LastSessionStatus = lastSessionStatus;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getRIMID() {
        return RIMID;
    }

    public void setRIMID(String RIMID) {
        this.RIMID = RIMID;
    }

    public String getSessionConnectionID() {
        return SessionConnectionID;
    }

    public void setSessionConnectionID(String sessionConnectionID) {
        SessionConnectionID = sessionConnectionID;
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

    @Override
    public String toString() {
        return "Sessioners{" +
                "SessionerId=" + SessionerId +
                ", SessionerCode='" + SessionerCode + '\'' +
                ", SessionerName='" + SessionerName + '\'' +
                ", SessionerType=" + SessionerType +
                ", HeadIcon='" + HeadIcon + '\'' +
                ", SessionerTheme='" + SessionerTheme + '\'' +
                ", LastSessionStatus=" + LastSessionStatus +
                ", Description='" + Description + '\'' +
                ", RIMID='" + RIMID + '\'' +
                ", SessionConnectionID='" + SessionConnectionID + '\'' +
                ", IsActive=" + IsActive +
                ", IsDeleted=" + IsDeleted +
                ", DeleterUserId=" + DeleterUserId +
                ", DeletionTime=" + DeletionTime +
                ", LastModificationTime=" + LastModificationTime +
                ", LastModifierUserId=" + LastModifierUserId +
                ", CreationTime=" + CreationTime +
                ", CreatorUserId=" + CreatorUserId +
                '}';
    }
}
