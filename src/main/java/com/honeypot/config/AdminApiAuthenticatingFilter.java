package com.honeypot.config;

import org.apache.shiro.web.filter.authc.FormAuthenticationFilter;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;

public class AdminApiAuthenticatingFilter extends FormAuthenticationFilter {

    @Override
    protected void saveRequestAndRedirectToLogin(ServletRequest request, ServletResponse response) throws IOException {
        try {
            request.getRequestDispatcher("/error/notLogin").forward(request, response);
        } catch (ServletException e) {
            e.printStackTrace();
        }
    }
}
