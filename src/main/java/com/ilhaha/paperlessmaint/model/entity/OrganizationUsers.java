package com.ilhaha.paperlessmaint.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * @author ilhaha
 * @Create 2025/10/24 19:06
 */
@TableName("OrganizationUsers")
public class OrganizationUsers {

    @TableField("Organization_Id")
    private Long organizationId;

    @TableField("User_Id")
    private Long userId;

    @Override
    public String toString() {
        return "OrganizationUsers{" +
                "organizationId=" + organizationId +
                ", userId=" + userId +
                '}';
    }

    public Long getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(Long organizationId) {
        this.organizationId = organizationId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
