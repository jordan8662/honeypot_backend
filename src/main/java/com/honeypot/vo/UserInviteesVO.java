package com.honeypot.vo;

import com.honeypot.entity.HoneyPotPurchaseLog;
import com.honeypot.entity.HoneyPotRelease;
import lombok.Data;

import java.util.List;

@Data
public class UserInviteesVO {

    private Integer invitees;
    private Integer totalReward;
    private List<HoneyPotPurchaseLog> inviteesList;
 }
