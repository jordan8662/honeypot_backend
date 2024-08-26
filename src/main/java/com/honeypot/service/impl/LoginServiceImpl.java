package com.honeypot.service.impl;

import com.honeypot.common.execption.CommonException;
import com.honeypot.common.execption.ExceptionCodeEnum;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.mapper.HoneyPotUserMapper;
import com.honeypot.service.ILoginService;
import com.honeypot.util.CryptoUtils;
import com.honeypot.util.JwtUtil;
import com.honeypot.vo.SignVo;
import com.honeypot.vo.UserLoginResVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.web3j.crypto.WalletUtils;

import java.util.UUID;

@Service
@Slf4j
public class LoginServiceImpl implements ILoginService {

    @Autowired
    HoneyPotUserMapper honeyPotUserMapper;
    @Override
    public String getNonce(String address) {

        boolean validAddress = WalletUtils.isValidAddress(address);
        if (!validAddress) {
            throw new CommonException(ExceptionCodeEnum.INVALID_ADDRESS);
        }
        String nonce = UUID.randomUUID().toString().replace("-", "");
        HoneyPotUser honeyPotUser = honeyPotUserMapper.selectByAddress(address);
        if(honeyPotUser == null){
            honeyPotUser = new HoneyPotUser();
            honeyPotUser.setUserAddress(address);
            honeyPotUserMapper.insert(honeyPotUser);
        }
        honeyPotUser.setNonce(nonce);
        honeyPotUserMapper.updateById(honeyPotUser);
        return nonce;
    }

    @Override
    public UserLoginResVo sign(SignVo signVo) {

        log.info("signVo:{}", signVo);
        //为了让链上mint nft的地址自动添加
        boolean validate = CryptoUtils.validate(signVo.getSignature(), signVo.getMessage(), signVo.getNonce(), signVo.getDomain());
        if (validate) {
            HoneyPotUser user = this.honeyPotUserMapper.selectByAddress(signVo.getAddress());
            if (!user.getNonce().equals(signVo.getNonce())) {
                throw new CommonException(ExceptionCodeEnum.LOGIN_FAIL);
            }
            if(StringUtils.isNotBlank(signVo.getInviteCode()) && user.getRelationFixed()==0){

                //更新邀请关系
                HoneyPotUser parent = honeyPotUserMapper.selectByCode(signVo.getInviteCode());
                if(parent != null
                        && !signVo.getAddress().equalsIgnoreCase(parent.getUserAddress())
                        && !signVo.getAddress().equalsIgnoreCase(parent.getParentAddress())){

                    user.setParentAddress(parent.getUserAddress());
                    this.honeyPotUserMapper.updateById(user);
                }
            }
            //登陆成功
            String token = JwtUtil.sign(user.getUserAddress());
            UserLoginResVo res = new UserLoginResVo();
            res.setAddress(user.getUserAddress());
            res.setJwtToken(token);
            res.setInviteCode(user.getInviteCode());
            return res;
        } else {
            throw new CommonException(ExceptionCodeEnum.LOGIN_FAIL);
        }
    }
}
