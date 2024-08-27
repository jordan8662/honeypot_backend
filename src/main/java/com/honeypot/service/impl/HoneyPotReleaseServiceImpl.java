package com.honeypot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.honeypot.entity.HoneyPotMintLog;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.mapper.*;
import com.honeypot.vo.HoneyPotPoolVO;
import com.honeypot.vo.HoneyPurchaseInfoVO;
import com.honeypot.entity.HoneyPotRelease;
import com.honeypot.service.IHoneyPotReleaseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.honeypot.vo.UserHoneyInfoVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
@Service
public class HoneyPotReleaseServiceImpl extends ServiceImpl<HoneyPotReleaseMapper, HoneyPotRelease> implements IHoneyPotReleaseService {

    @Autowired
    HoneyPotReleaseMapper honeyPotReleaseMapper;
    @Autowired
    HoneyPotPurchaseLogMapper honeyPotPurchaseLogMapper;
    @Autowired
    HoneyPotMintLogMapper honeyPotMintLogMapper;
    @Autowired
    HoneyPotUserMapper honeyPotUserMapper;
    @Autowired
    HoneyPotStakeRecordMapper honeyPotStakeRecordMapper;
    @Autowired
    HoneyPotReleaseRecordMapper honeyPotReleaseRecordMapper;
    @Override
    public HoneyPurchaseInfoVO info() {

        HoneyPurchaseInfoVO honeyPurchaseInfoDTO = new HoneyPurchaseInfoVO();
        //查询已售卖总数
        Integer totalQuantity = honeyPotPurchaseLogMapper.selectTotalQuantity();
        //查询当前所有等级
        List<HoneyPotRelease> honeyPotReleases = honeyPotReleaseMapper.selectList(null);

        honeyPurchaseInfoDTO.setHoneyPotReleases(honeyPotReleases);
        honeyPurchaseInfoDTO.setSalesQuantity(totalQuantity);
        return honeyPurchaseInfoDTO;

    }

    @Override
    public UserHoneyInfoVO myHoneyInfo(String address) {

        UserHoneyInfoVO userHoneyInfo = new UserHoneyInfoVO();
        //查询已解锁的额度
        HoneyPotUser user = honeyPotUserMapper.selectByAddress(address);
        //查询购买的数量
        QueryWrapper<HoneyPotMintLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_address", address);
        List<HoneyPotMintLog> nftList = honeyPotMintLogMapper.selectList(queryWrapper);
        if(nftList.isEmpty()){
            userHoneyInfo.setBalance(user.getBalance());
            userHoneyInfo.setLockedHoney(BigDecimal.ZERO);
            userHoneyInfo.setNfts(0);
            return userHoneyInfo;
        }
        List<HoneyPotRelease> honeyPotReleases = honeyPotReleaseMapper.selectList(null);
        BigDecimal totalQuantity = new BigDecimal(0);
        for (HoneyPotMintLog honeyPotMintLog : nftList) {
            int tokenId = honeyPotMintLog.getTokenId();
            for (HoneyPotRelease honeyPotRelease : honeyPotReleases) {
                if(tokenId >= honeyPotRelease.getMin() && tokenId <= honeyPotRelease.getMax()){
                    totalQuantity = totalQuantity.add(honeyPotRelease.getQuantityPerNft());
                    break;
                }
            }
        }
        userHoneyInfo.setBalance(user.getBalance());
        BigDecimal released = honeyPotReleaseRecordMapper.selectTotalReleasedByUser(address);
        userHoneyInfo.setLockedHoney(totalQuantity.subtract(released));
        userHoneyInfo.setNfts(nftList.size());
        return userHoneyInfo;
    }

    @Override
    public List<HoneyPotPoolVO> stakingPoolInfo() {

        List<HoneyPotPoolVO> result = new ArrayList<>();
        List<HoneyPotRelease> honeyPotReleases = honeyPotReleaseMapper.selectList(null);
        for (HoneyPotRelease honeyPotRelease : honeyPotReleases) {

            BigDecimal halfFactor = new BigDecimal("0.5");
            //计算每个池子
            Integer releaseDays = honeyPotRelease.getReleaseDays();
            BigDecimal quantityPerNft = honeyPotRelease.getQuantityPerNft();
            int maxStakeAmount = honeyPotRelease.getMax()-honeyPotRelease.getMin()+1;
            //查询该池子总质押
            Integer currentStakedAmount = honeyPotStakeRecordMapper.selectStakeCount(honeyPotRelease.getId());
            //查询该池子总释放
            BigDecimal totalReleased = honeyPotReleaseRecordMapper.selectTotalReleased(honeyPotRelease.getId());
            
            // 计算 (200,000/300)
            BigDecimal baseRate = quantityPerNft.divide(new BigDecimal(releaseDays), 2, RoundingMode.DOWN);
            // 计算 (200,000/300) * 当前质押数量
            BigDecimal part1 = baseRate.multiply(BigDecimal.valueOf(currentStakedAmount));
            // 计算 (200,000/300) * (5000 - 当前质押数量) * 0.5
            BigDecimal part2 = baseRate.multiply(BigDecimal.valueOf(maxStakeAmount-currentStakedAmount)).multiply(halfFactor);
            BigDecimal todayHoneyInPool = part1.add(part2);

            //计算总剩余
            BigDecimal remaining = quantityPerNft.multiply(BigDecimal.valueOf(maxStakeAmount)).subtract(totalReleased);
            BigDecimal remainingRate = remaining.divide(quantityPerNft.multiply(BigDecimal.valueOf(maxStakeAmount)), 4, RoundingMode.DOWN);
            //释放速率
            BigDecimal unlockedRate;
            if(currentStakedAmount != 0){
                unlockedRate  = todayHoneyInPool.divide(BigDecimal.valueOf(currentStakedAmount), 2, RoundingMode.DOWN);
            }else {
                unlockedRate = BigDecimal.ZERO;
                todayHoneyInPool = BigDecimal.ZERO;
            }
            HoneyPotPoolVO honeyPotPoolVO = new HoneyPotPoolVO();
            honeyPotPoolVO.setPoolId(honeyPotRelease.getId());
            honeyPotPoolVO.setTotalStakedNfts(currentStakedAmount);
            honeyPotPoolVO.setTodayHoneyInPool(todayHoneyInPool);
            honeyPotPoolVO.setRemainingHoneyInPool(remaining);
            honeyPotPoolVO.setRemainingRate(remainingRate);
            honeyPotPoolVO.setUnlockRate(unlockedRate);
            result.add(honeyPotPoolVO);
        }
        return result;
    }

    @Override
    public Integer myStakingNftCount(String address, Integer poolId) {

        return honeyPotStakeRecordMapper.selectStakeCountByUser(address,poolId);
    }


}
