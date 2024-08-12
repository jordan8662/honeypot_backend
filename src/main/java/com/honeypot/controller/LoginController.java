package com.honeypot.controller;

import com.honeypot.common.Result;
import com.honeypot.service.IHoneyPotUserService;
import com.honeypot.service.ILoginService;
import com.honeypot.vo.SignVo;
import com.honeypot.vo.UserInviteesVO;
import com.honeypot.vo.UserLoginResVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@RestController
@RequestMapping("login")
public class LoginController {

    @Autowired
    ILoginService loginService;

    @GetMapping("getNonce/{address}")
    public Result<String> getNonce(@PathVariable(value = "address") String address){
        return Result.success(loginService.getNonce(address));
    }

    /**
     * 签名解析登录
     * @param signVo
     */
    @PostMapping("sign")
    public Result<UserLoginResVo> sign(@RequestBody SignVo signVo) {
        return Result.success(loginService.sign(signVo));
    }

}
