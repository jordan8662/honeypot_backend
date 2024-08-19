package com.honeypot.vo;

import com.honeypot.entity.HoneyPotPurchaseLog;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class HoneyPotPoolVO {

    private Integer poolId;
    private Integer totalStakedNfts;
    private BigDecimal todayHoneyInPool;
    private BigDecimal remainingHoneyInPool;
    private BigDecimal remainingRate;
    private BigDecimal unlockRate;
 }
