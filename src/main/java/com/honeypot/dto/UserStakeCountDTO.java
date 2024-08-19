package com.honeypot.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserStakeCountDTO {

    private String address;
    private Integer totalNftCount;
    private BigDecimal totalHoney;
 }
