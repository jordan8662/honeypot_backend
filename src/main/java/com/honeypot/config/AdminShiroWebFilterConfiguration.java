package com.honeypot.config;



import org.apache.shiro.spring.config.web.autoconfigure.ShiroWebFilterConfiguration;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class AdminShiroWebFilterConfiguration extends ShiroWebFilterConfiguration {

    @Bean
    @Override
    protected ShiroFilterFactoryBean shiroFilterFactoryBean() {
        return super.shiroFilterFactoryBean();
    }

    @Bean
    @Override
    protected FilterRegistrationBean filterShiroFilterRegistrationBean() throws Exception {
        //这里排除掉一些资源文件，避免性能损耗
        FilterRegistrationBean registrationBean = super.filterShiroFilterRegistrationBean();
        registrationBean.setUrlPatterns(Arrays.asList("/templates/admin/page/*", "/templates/admin/index.html", "/templates/admin/login.html", "/templates/admin/v1/*"));
        return registrationBean;
    }

    @Bean
    @Override
    protected List<String> globalFilters() {
        return super.globalFilters();
    }
}
