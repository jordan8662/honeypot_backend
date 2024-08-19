package com.honeypot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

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
public class HoneyPotMintLog implements Serializable {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String userAddress;

    private Integer tokenId;

    private String txHash;

    private BigInteger blockNumber;

    private BigDecimal honey;

}
