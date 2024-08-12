package com.honeypot.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
@Slf4j
public class LoginServiceImpl implements ILoginService {

    @Autowired
    HoneyPotUserMapper honeyPotUserMapper;
    @Override
    public String getNonce(String address) {


        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;
        String formattedDateTime = localDateTime.format(formatter);
        String uid = UUID.randomUUID().toString().replace("-", "");
        return "https://honeypot.daobase.ai wants you to sign in with your account:\n" + address + "\n\nSign in with ethereum to DAOBase\n\nURI: https://honeypot.daobase.ai\nVersion: 1\nNonce: " + uid + "\nIssued At: " + formattedDateTime + "\n ";

    }

    @Override
    public UserLoginResVo sign(SignVo signVo) {

        log.info("signVo:{}", signVo);
        //为了让链上mint nft的地址自动添加
        boolean validate = CryptoUtils.validate(signVo.getSignature(), signVo.getNonce(), signVo.getAddress());
        if (validate) {
            String address = signVo.getAddress().toLowerCase();
            HoneyPotUser user = this.honeyPotUserMapper.selectByAddress(address);
            if (user == null) {
                user = new HoneyPotUser();
                user.setUserAddress(address);
                this.honeyPotUserMapper.insert(user);
                log.info("user save success user:{}", JSONObject.toJSONString(user));
            }
            if(StringUtils.isNotBlank(signVo.getInviteCode()) && user.getRelationFixed()==0){

                //更新邀请关系
                HoneyPotUser parent = honeyPotUserMapper.selectByCode(signVo.getInviteCode());
                if(parent != null){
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
            throw new CommonException(ExceptionCodeEnum.login_fail);
        }
    }
}
