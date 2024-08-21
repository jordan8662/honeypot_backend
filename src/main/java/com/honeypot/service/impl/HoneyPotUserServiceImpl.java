package com.honeypot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.honeypot.common.execption.CommonException;
import com.honeypot.common.execption.ExceptionCodeEnum;
import com.honeypot.entity.HoneyPotPurchaseLog;
import com.honeypot.entity.HoneyPotRelease;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.mapper.*;
import com.honeypot.service.IHoneyPotUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.honeypot.vo.UserInviteesVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    @Autowired
    HoneyPotStakeRecordMapper honeyPotStakeRecordMapper;
    @Autowired
    HoneyPotMintLogMapper honeyPotMintLogMapper;
    @Autowired
    HoneyPotReleaseMapper honeyPotReleaseMapper;

    @Override
    public UserInviteesVO inviteList(String address) {

        QueryWrapper<HoneyPotPurchaseLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("referrer", address);
        queryWrapper.orderByDesc("block_timestamp");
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

    @Override
    public void boundInviteCode(String address, String inviteCode) {

        HoneyPotUser user = honeyPotUserMapper.selectByAddress(address);
        if(StringUtils.isNotBlank(inviteCode) && user.getRelationFixed()==0){

            //更新邀请关系
            HoneyPotUser parent = honeyPotUserMapper.selectByCode(inviteCode);
            if(parent != null
                    && !address.equalsIgnoreCase(parent.getUserAddress())
                    && !address.equalsIgnoreCase(parent.getParentAddress())){

                user.setParentAddress(parent.getUserAddress());
                this.honeyPotUserMapper.updateById(user);
            }
        }

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void stakeNft(String address) {

        //查询尚未质押的tokenId
        List<Integer> tokenIds = honeyPotMintLogMapper.selectUnStakedTokenId(address);
        //批量质押
        if(tokenIds.isEmpty()){
            throw new CommonException(ExceptionCodeEnum.STAKE_NFT_NO_TOKEN_ID);
        }
        List<HoneyPotRelease> honeyPotReleases = honeyPotReleaseMapper.selectList(null);
        for (Integer tokenId : tokenIds) {
            Integer poolId = 0;
            for (HoneyPotRelease honeyPotRelease : honeyPotReleases) {
                if(tokenId >= honeyPotRelease.getMin() && tokenId <= honeyPotRelease.getMax()){
                    poolId = honeyPotRelease.getId();
                    break;
                }
            }
            if(poolId == 0){
                throw new CommonException(ExceptionCodeEnum.STAKE_NFT_NO_POOL_ID);
            }
            honeyPotStakeRecordMapper.stakeNft(address, poolId, tokenId);
        }

    }

    @Override
    public void unstakeNft(String address) {

        honeyPotStakeRecordMapper.unstakeNft(address);

    }
}
