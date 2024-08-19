package com.honeypot.scheduled;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.honeypot.common.ChainEnum;
import com.honeypot.dto.UserStakeCountDTO;
import com.honeypot.entity.HoneyPotMintLog;
import com.honeypot.entity.HoneyPotRelease;
import com.honeypot.mapper.*;
import com.honeypot.util.Web3jFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.web3j.abi.datatypes.Address;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameter;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.methods.request.EthFilter;
import org.web3j.protocol.core.methods.response.EthLog;
import org.web3j.protocol.core.methods.response.Log;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

@Slf4j
@Component
public class HoneyReleaseJob {

    @Autowired
    private HoneyPotReleaseMapper honeyPotReleaseMapper;
    @Autowired
    private HoneyPotReleaseRecordMapper honeyPotReleaseRecordMapper;
    @Autowired
    private HoneyPotStakeRecordMapper honeyPotStakeRecordMapper;
    @Autowired
    private HoneyPotUserMapper honeyPotUserMapper;


    @Scheduled(cron = "0 0 0 * * ?")
//    @Scheduled(fixedDelay = 5 * 1000)
    public void  release() throws IOException {

        log.info("Honey开始释放...");
        //查询当天是否开启
        QueryWrapper<HoneyPotRelease> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("is_open", 1);
        List<HoneyPotRelease> honeyPotReleases = honeyPotReleaseMapper.selectList(queryWrapper);
        if(honeyPotReleases.isEmpty()){
            return;
        }
        HashMap<Integer, BigDecimal> yesterdayHoneyInPoolMap = new HashMap<>();
        HashMap<Integer, List<UserStakeCountDTO>> yesterdayUserListMap = new HashMap<>();
        for (HoneyPotRelease honeyPotRelease : honeyPotReleases) {

            BigDecimal halfFactor = new BigDecimal("0.5");
            //计算每个池子
            Integer releaseDays = honeyPotRelease.getReleaseDays();
            BigDecimal quantityPerNft = honeyPotRelease.getQuantityPerNft();
            int maxStakeAmount = honeyPotRelease.getMax() - honeyPotRelease.getMin() + 1;
            //查询该池子总质押
            List<UserStakeCountDTO> userList = honeyPotStakeRecordMapper.selectStakeUserList(honeyPotRelease.getId());
            int currentStakedAmount = userList.stream()
                    .mapToInt(UserStakeCountDTO::getTotalNftCount)
                    .sum();
            if(currentStakedAmount == 0){
                continue;
            }
            //查询该池子总释放
            BigDecimal totalReleased = honeyPotReleaseRecordMapper.selectTotalReleased(honeyPotRelease.getId());

            // 计算 (200,000/300)
            BigDecimal baseRate = quantityPerNft.divide(new BigDecimal(releaseDays), 2, RoundingMode.DOWN);
            // 计算 (200,000/300) * 当前质押数量
            BigDecimal part1 = baseRate.multiply(BigDecimal.valueOf(currentStakedAmount));
            // 计算 (200,000/300) * (5000 - 当前质押数量) * 0.5
            BigDecimal part2 = baseRate.multiply(BigDecimal.valueOf(maxStakeAmount - currentStakedAmount)).multiply(halfFactor);
            BigDecimal todayHoneyInPool = part1.add(part2);

            //计算总剩余
            BigDecimal remaining = quantityPerNft.multiply(BigDecimal.valueOf(maxStakeAmount)).subtract(totalReleased);
            if(remaining.compareTo(BigDecimal.ZERO) <= 0){
                continue;
            }
            //释放速率
            BigDecimal unlockedRate = todayHoneyInPool.divide(BigDecimal.valueOf(currentStakedAmount), 2, RoundingMode.DOWN);
            yesterdayHoneyInPoolMap.put(honeyPotRelease.getId(), unlockedRate);
            yesterdayUserListMap.put(honeyPotRelease.getId(), userList);
        }
        //开始发放每个池子的honey
        for (Integer poolId : yesterdayHoneyInPoolMap.keySet()) {
            BigDecimal unlockedRate = yesterdayHoneyInPoolMap.get(poolId);
            List<UserStakeCountDTO> userList = yesterdayUserListMap.get(poolId);
            for (UserStakeCountDTO userStakeCountDTO : userList) {
                userStakeCountDTO.setTotalHoney(new BigDecimal(userStakeCountDTO.getTotalNftCount()).add(unlockedRate));
            }
            //发放honey
            honeyPotReleaseRecordMapper.batchReleaseHoney(poolId,userList);
            //更新余额
            honeyPotUserMapper.batchUpdateBalance(userList);
        }

        log.info("Honey释放完成...");}
}
