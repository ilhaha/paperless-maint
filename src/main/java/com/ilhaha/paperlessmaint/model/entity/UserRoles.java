package com.ilhaha.paperlessmaint.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * @author ilhaha
 * @Create 2025/10/24 19:06
 */
@TableName("UserRoles")
public class UserRoles {

    @TableField("User_Id")
    private Long userId;

    @TableField("Role_Id")
    private String roleId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    @Override
    public String toString() {
        return "UserRoles{" +
                "userId=" + userId +
                ", roleId='" + roleId + '\'' +
                '}';
    }
}
