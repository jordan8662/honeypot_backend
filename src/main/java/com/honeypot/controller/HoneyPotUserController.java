package com.honeypot.controller;

import com.honeypot.anno.JwtToken;
import com.honeypot.common.Result;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.service.IHoneyPotUserService;
import com.honeypot.util.JwtUtil;
import com.honeypot.vo.UserInviteesVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@RestController
@RequestMapping("user")
public class HoneyPotUserController {

    @Autowired
    IHoneyPotUserService honeyPotUserService;

    /**
     * 查询邀请码
     */
    @JwtToken
    @RequestMapping("info")
    public Result<HoneyPotUser> info(HttpServletRequest request){

        String address = JwtUtil.getUserAddressByRequest(request);
        HoneyPotUser user = honeyPotUserService.info(address);
        return Result.success(user);
    }

    /**
     * 查询邀请列表
     */
    @RequestMapping("inviteList")
    public Result<UserInviteesVO> inviteList(String address){
        UserInviteesVO vo = honeyPotUserService.inviteList(address);
        return Result.success(vo);
    }

    /**
     * 校验并返回上级地址
     */
    @RequestMapping("validReferrer/{buyer}/{referrer}")
    public Result<String> getParentAddress(@PathVariable("buyer") String buyer, @PathVariable("referrer") String referrer){

        String address = honeyPotUserService.parentAddress(buyer,referrer);
        return Result.success(address);
    }

}
