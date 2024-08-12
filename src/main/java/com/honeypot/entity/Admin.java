package com.honeypot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 管理员表
 *
 * @since 2021-04-18
 */
@Data
@TableName("templates/admin")
public class Admin implements Serializable {
    private static final long serialVersionUID = 1;

    @TableId(
            type = IdType.AUTO
    )
    private Long id;

    /**
     * 管理员姓名
     */
    private String name;

    /**
     * 登陆名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 菜单权限，逗号分隔，只包含叶子节点
     */
    @TableField("menu_permissions")
    private String menuPermissions;

    /**
     * 菜单权限，都好分隔，包含非叶子节点
     */
    @TableField("all_menu_permissions")
    private String allMenuPermissions;

    /**
     * 状态，1：启用，0：停用
     */
    private Integer status;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private Date updateTime;
}
