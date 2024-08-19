package com.honeypot.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserHoneyInfoVO {

    private Integer nfts;
    private BigDecimal lockedHoney;
    private BigDecimal balance;
 }
