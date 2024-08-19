package com.honeypot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author wyf
 * @since 2021-10-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("config_setting")
public class ConfigSetting extends Model<ConfigSetting> {

private static final long serialVersionUID=1L;

        @TableId(value = "id", type = IdType.AUTO)
        private Integer id;

    @TableField("code")
    private String code;

    @TableField("name")
    private String name;

    @TableField("value")
    private String value;

    @TableField("pid")
    private Integer pid;

    @TableField("type")
    private String type;

    @TableField("description")
    private String description;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;


@Override
protected Serializable pkVal() {
            return this.id;
        }

        }