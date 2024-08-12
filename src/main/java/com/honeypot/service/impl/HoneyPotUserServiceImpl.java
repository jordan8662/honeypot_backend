package com.honeypot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.honeypot.common.execption.CommonException;
import com.honeypot.common.execption.ExceptionCodeEnum;
import com.honeypot.entity.HoneyPotPurchaseLog;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.mapper.HoneyPotPurchaseLogMapper;
import com.honeypot.mapper.HoneyPotUserMapper;
import com.honeypot.service.IHoneyPotUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.honeypot.vo.UserInviteesVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
@Service
public class HoneyPotUserServiceImpl extends ServiceImpl<HoneyPotUserMapper, HoneyPotUser> implements IHoneyPotUserService {

    @Autowired
    HoneyPotUserMapper honeyPotUserMapper;
    @Autowired
    HoneyPotPurchaseLogMapper honeyPotPurchaseLogMapper;

    @Override
    public UserInviteesVO inviteList(String address) {

        QueryWrapper<HoneyPotPurchaseLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("referrer", address);
        List<HoneyPotPurchaseLog> list = honeyPotPurchaseLogMapper.selectList(queryWrapper);
        //按地址去重
        Set<String> invitees = new HashSet<>();
        Integer totalPurchase = 0;
        for (HoneyPotPurchaseLog honeyPotPurchaseLog : list) {
            invitees.add(honeyPotPurchaseLog.getBuyer());
            totalPurchase += honeyPotPurchaseLog.getQuantity();
        }
        UserInviteesVO res = new UserInviteesVO();
        res.setInvitees(invitees.size());
        res.setTotalReward(totalPurchase*50);
        res.setInviteesList(list);
        return res;
    }

    @Override
    public String parentAddress(String user, String parentAddress) {

        return parentAddress;
    }

    @Override
    public HoneyPotUser info(String address) {

        return honeyPotUserMapper.selectByAddress(address);
    }
}
