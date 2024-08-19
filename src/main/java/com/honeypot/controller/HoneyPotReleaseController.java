package com.honeypot.controller;

import com.honeypot.anno.JwtToken;
import com.honeypot.common.Result;
import com.honeypot.util.JwtUtil;
import com.honeypot.vo.HoneyPotPoolVO;
import com.honeypot.vo.HoneyPurchaseInfoVO;
import com.honeypot.service.IHoneyPotReleaseService;
import com.honeypot.vo.UserHoneyInfoVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("honey")
public class HoneyPotReleaseController {

    @Autowired
    IHoneyPotReleaseService honeyPotReleaseService;

    @RequestMapping("stats")
    public Result<HoneyPurchaseInfoVO> stats(){

        HoneyPurchaseInfoVO info = honeyPotReleaseService.info();
        return Result.success(info);
    }

    @JwtToken
    @RequestMapping("myHoneyInfo")
    public Result<UserHoneyInfoVO> myHoneyInfo(HttpServletRequest request){

        String address = JwtUtil.getUserAddressByRequest(request);
        UserHoneyInfoVO info = honeyPotReleaseService.myHoneyInfo(address);
        return Result.success(info);
    }

    @RequestMapping("stakingPoolInfo")
    public Result<List<HoneyPotPoolVO>> stakingPoolInfo(){

        List<HoneyPotPoolVO> info = honeyPotReleaseService.stakingPoolInfo();
        return Result.success(info);
    }

    @JwtToken
    @RequestMapping("myStakingNftCount")
    public Result<Integer> myStakingNftCount(HttpServletRequest request, Integer poolId){

        String address = JwtUtil.getUserAddressByRequest(request);
        Integer count = honeyPotReleaseService.myStakingNftCount(address, poolId);
        return Result.success(count);
    }

}
