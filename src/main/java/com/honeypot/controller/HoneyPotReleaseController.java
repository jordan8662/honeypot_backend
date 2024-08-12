package com.honeypot.controller;

import com.honeypot.common.Result;
import com.honeypot.vo.HoneyPurchaseInfoVO;
import com.honeypot.service.IHoneyPotReleaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
