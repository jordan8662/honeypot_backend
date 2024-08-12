package com.honeypot.controller.admin;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.mgt.DefaultSecurityManager;
import org.apache.shiro.web.util.WebUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@RequestMapping("admin")
@Controller
public class AdminIndexController {

    @Value("${shiro.successUrl}")
    private String successUrl;

    @GetMapping(value = "login.html")
    public String loginPage(HttpServletRequest request) {
        return "admin/login.html";
    }

    /**
     * 为啥要支持post
     * 因为post登陆失败后，filter仍然放行的，这里可以提示错误原因
     */
    @PostMapping(value = "login.html")
    public
    String login(HttpServletRequest request, HttpServletResponse response) {
        if (SecurityUtils.getSubject().isAuthenticated()) {
            try {
                WebUtils.issueRedirect(request, response, successUrl);
            } catch (IOException e) {
                e.printStackTrace();
            }
            return null;
        }
        return "admin/login.html";
    }

    /**
     * 为啥要支持post
     * 因为post登陆失败后，filter仍然放行的，这里可以提示错误原因
     */
    @GetMapping(value = "index.html")
    public
    String index(HttpServletRequest request, HttpServletResponse response) {
        request.setAttribute("user", SecurityUtils.getSubject().getPrincipals().getPrimaryPrincipal());
        return "admin/index.html";
    }
}
