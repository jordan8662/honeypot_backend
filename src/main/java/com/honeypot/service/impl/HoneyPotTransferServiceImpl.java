package com.honeypot.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.honeypot.common.execption.CommonException;
import com.honeypot.common.execption.ExceptionCodeEnum;
import com.honeypot.entity.HoneyPotTransfer;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.mapper.HoneyPotTransferMapper;
import com.honeypot.mapper.HoneyPotUserMapper;
import com.honeypot.service.IHoneyPotTransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.web3j.crypto.WalletUtils;

import java.math.BigDecimal;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
@Service
public class HoneyPotTransferServiceImpl extends ServiceImpl<HoneyPotTransferMapper, HoneyPotTransfer> implements IHoneyPotTransferService {

    @Autowired
    HoneyPotUserMapper honeyPotUserMapper;
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void transfer(String from, String to, BigDecimal quantity) {

        //最低转账为1
        if(quantity.compareTo(BigDecimal.ONE) < 0 || from.equalsIgnoreCase(to) || !WalletUtils.isValidAddress(to)) {
            throw new CommonException(ExceptionCodeEnum.PARAMETER_IS_INVALID);
        }
        //查询from 余额
        HoneyPotUser user = honeyPotUserMapper.selectByAddress(from);
        if(user.getBalance().compareTo(quantity) < 0) {
            throw new CommonException(ExceptionCodeEnum.INSUFFICIENT_FUNDS);
        }
        HoneyPotUser toUser = honeyPotUserMapper.selectByAddress(to);
        if(toUser == null) {
            toUser = new HoneyPotUser();
            toUser.setUserAddress(to);
            honeyPotUserMapper.insert(toUser);
        }
        HoneyPotTransfer transfer = new HoneyPotTransfer();
        transfer.setFromAddress(from);
        transfer.setToAddress(to);
        transfer.setTotalHoney(quantity);
        //手续费1%
        transfer.setFee(quantity.multiply(new BigDecimal("0.01")));
        this.save(transfer);
        //更新from \to 地址余额
        honeyPotUserMapper.updateBalance(from, quantity.negate());
        honeyPotUserMapper.updateBalance(to, quantity.subtract(transfer.getFee()));

    }
}
