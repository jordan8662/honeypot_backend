package com.honeypot.config;

import at.pollux.thymeleaf.shiro.dialect.ShiroDialect;
import org.apache.shiro.realm.Realm;
import org.apache.shiro.realm.jdbc.JdbcRealm;
import org.apache.shiro.spring.web.config.DefaultShiroFilterChainDefinition;
import org.apache.shiro.spring.web.config.ShiroFilterChainDefinition;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.subject.SimplePrincipalCollection;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.util.Objects;

@Configuration
public class AdminSecurityConfig {
    @Bean
    public ShiroDialect shiroDialect() {
        return new ShiroDialect();
    }

    @Bean
    public ShiroFilterChainDefinition shiroFilterChainDefinition() {
        DefaultShiroFilterChainDefinition chainDefinition = new DefaultShiroFilterChainDefinition();
        //这里对shiroFilter进来的请求进行具体的权限划分
        chainDefinition.addPathDefinition("/templates/admin/v1/api/**", "aapiauthc");
        chainDefinition.addPathDefinition("/templates/admin/**", "authc");
        return chainDefinition;
    }

    //这里有坑，必须返回Realm，JdbcRealm不能被声明返回，他会导致ShiroWebAutoConfiguration的authorizer不生成bean
    @Bean
    public Realm realm(DataSource dataSource) {
        JdbcRealm jdbcRealm = new JdbcRealm() {

            @Override
            public boolean isPermitted(PrincipalCollection principals, String permission) {
                SimplePrincipalCollection user = (SimplePrincipalCollection) principals.getPrimaryPrincipal();
                if (Objects.equals(user.getPrimaryPrincipal(), "templates/admin")) {
                    return true;
                }
                return super.isPermitted(principals, permission);
            }

            @Override
            public boolean hasRole(PrincipalCollection principals, String roleIdentifier) {
                SimplePrincipalCollection user = (SimplePrincipalCollection) principals.getPrimaryPrincipal();
                if (Objects.equals(user.getPrimaryPrincipal(), "templates/admin")) {
                    return true;
                }

                return super.hasRole(principals, roleIdentifier);
            }
        };
        jdbcRealm.setDataSource(dataSource);
        jdbcRealm.setAuthenticationQuery("select password from honey_pot_admin where username = ?");
        jdbcRealm.setUserRolesQuery("select role_name from honey_pot_admin_roles where admin_name = ?");
        return jdbcRealm;
    }

    @Bean(name = "aapiauthc")
    public AdminApiAuthenticatingFilter adminApiAuthenticatingFilter() {
        return new AdminApiAuthenticatingFilter();
    }

    /**
     * 该bean用来取消springboot对filter的自动添加到servlet容器
     */
    @Bean
    public FilterRegistrationBean registration(AdminApiAuthenticatingFilter filter) {
        FilterRegistrationBean registration = new FilterRegistrationBean(filter);
        registration.setEnabled(false);
        return registration;
    }
}
