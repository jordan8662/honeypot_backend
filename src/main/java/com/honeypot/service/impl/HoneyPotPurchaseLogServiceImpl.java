package com.honeypot.service.impl;

import com.honeypot.entity.HoneyPotPurchaseLog;
import com.honeypot.mapper.HoneyPotPurchaseLogMapper;
import com.honeypot.service.IHoneyPotPurchaseLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.math.BigInteger;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
@Service
public class HoneyPotPurchaseLogServiceImpl extends ServiceImpl<HoneyPotPurchaseLogMapper, HoneyPotPurchaseLog> implements IHoneyPotPurchaseLogService {


    @Override
    public BigInteger selectNewestBlock(String chain) {

        //该从honey_pot_logs_latest_block 获取
       return baseMapper.selectLatestBlock(chain);
    }

    @Override
    public Boolean logsIsExist(String chain, BigInteger blockNumber, BigInteger logIndex) {

        return baseMapper.logsIsExist(chain, blockNumber, logIndex);
    }

    @Override
    public void updateLatestBlock(String chain, BigInteger currentBlock) {

        baseMapper.updateLatestBlock(chain, currentBlock);
    }
}
