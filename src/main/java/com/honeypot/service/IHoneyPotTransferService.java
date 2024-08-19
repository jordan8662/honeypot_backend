package com.honeypot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.honeypot.entity.HoneyPotMintLog;
import com.honeypot.entity.HoneyPotTransfer;

import java.math.BigDecimal;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
public interface IHoneyPotTransferService extends IService<HoneyPotTransfer> {

    void transfer(String from, String to, BigDecimal quantity);

}
