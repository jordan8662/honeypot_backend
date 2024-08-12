package com.honeypot.vo;

import com.honeypot.entity.HoneyPotRelease;
import lombok.Data;

import java.util.List;

@Data
public class HoneyPurchaseInfoVO {

    private Integer salesQuantity;
    private List<HoneyPotRelease> honeyPotReleases;
 }
