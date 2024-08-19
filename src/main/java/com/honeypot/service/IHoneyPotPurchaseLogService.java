package com.honeypot.service;

import com.honeypot.entity.HoneyPotPurchaseLog;
import com.baomidou.mybatisplus.extension.service.IService;

import java.math.BigInteger;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
public interface IHoneyPotPurchaseLogService extends IService<HoneyPotPurchaseLog> {

    BigInteger selectNewestBlock(String chain);

    Boolean logsIsExist(String chain, BigInteger blockNumber, BigInteger logIndex);

    void updateLatestBlock(String chain, BigInteger currentBlock);
}
