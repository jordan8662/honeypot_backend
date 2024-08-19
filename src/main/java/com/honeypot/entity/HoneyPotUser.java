package com.honeypot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class HoneyPotUser implements Serializable {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String userAddress;

    private String inviteCode;

    @TableField("parent_address")
    private String parentAddress;

    @TableField("relation_fixed")
    private Integer relationFixed;
    private LocalDateTime updateTime;
    private String nonce;
    private BigDecimal balance;


}
