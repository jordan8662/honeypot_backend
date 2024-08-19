package com.honeypot.controller;

import com.honeypot.anno.JwtToken;
import com.honeypot.anno.SubmitLimit;
import com.honeypot.common.Result;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.service.IHoneyPotTransferService;
import com.honeypot.service.IHoneyPotUserService;
import com.honeypot.util.JwtUtil;
import com.honeypot.vo.HoneyPotTransferRequestVO;
import com.honeypot.vo.UserInviteesVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@RestController
@RequestMapping("user")
public class HoneyPotUserController {

    @Autowired
    IHoneyPotUserService honeyPotUserService;
    @Autowired
    IHoneyPotTransferService honeyPotTransferService;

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
    @JwtToken
    @RequestMapping("inviteList")
    public Result<UserInviteesVO> inviteList(HttpServletRequest request){
        String address = JwtUtil.getUserAddressByRequest(request);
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

    /**
     * 绑定邀请码
     */
    @JwtToken
    @RequestMapping("boundInviteCode")
    public Result<String> boundInviteCode(HttpServletRequest request,String inviteCode){

        String address = JwtUtil.getUserAddressByRequest(request);
        honeyPotUserService.boundInviteCode(address,inviteCode);
        return Result.success(null);
    }

    @JwtToken
    @SubmitLimit(seconds = 5, maxCount = 1)
    @PostMapping("stakeNft")
    public Result<String> stakeNft(HttpServletRequest request){

        String address = JwtUtil.getUserAddressByRequest(request);
        honeyPotUserService.stakeNft(address);
        return Result.success(null);
    }

    @JwtToken
    @SubmitLimit(seconds = 5, maxCount = 1)
    @PostMapping("unstakeNft")
    public Result<String> unstakeNft(HttpServletRequest request){

        String address = JwtUtil.getUserAddressByRequest(request);
        honeyPotUserService.unstakeNft(address);
        return Result.success(null);
    }

    @JwtToken
    @SubmitLimit(seconds = 5, maxCount = 1)
    @PostMapping("transfer")
    public Result<String> transfer(HttpServletRequest request, @RequestBody HoneyPotTransferRequestVO vo){

        String address = JwtUtil.getUserAddressByRequest(request);
        honeyPotTransferService.transfer(address,vo.getToAddress(),vo.getQuantity());
        return Result.success(null);
    }

}
