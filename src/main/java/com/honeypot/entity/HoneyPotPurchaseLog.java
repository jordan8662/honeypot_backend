package com.honeypot.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
public class HoneyPotPurchaseLog implements Serializable {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String chain;

    private String txHash;

    private String buyer;

    private Integer quantity;

    private String tokenType;

    private BigDecimal totalPrice;

    private String referrer;

    private BigDecimal referrerReward;

    private BigInteger blockNumber;

    private BigInteger blockTimestamp;

    private BigInteger logIndex;


}
