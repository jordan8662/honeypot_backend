package com.honeypot.vo;

import lombok.Data;
import lombok.NonNull;

import java.math.BigDecimal;
@Data
public class HoneyPotTransferRequestVO {

    @NonNull
    private String toAddress;
    @NonNull
    private BigDecimal quantity;
}
