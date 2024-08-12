package com.honeypot.config;

import com.honeypot.util.JwtInterceptor;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.SessionTrackingMode;
import java.util.Collections;

@Configuration
public class MyWebMvcConfigurer implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authenticationInterceptor()).addPathPatterns("/**");    // 拦截所有请求，通过判断是否有 @LoginRequired 注解 决定是否需要登录
    }
    @Bean
    public JwtInterceptor authenticationInterceptor() {
        return new JwtInterceptor();
    }

    /**
     * 详情见：sendRedirect方法的response.encodeRedirectURL(targetUrl)，这里会在一定（未知）情况下生成;jsessionid=xxx
     *
     * @return
     */
    @Bean
    public ServletContextInitializer servletContextInitializer() {
        return new ServletContextInitializer() {
            @Override
            public void onStartup(ServletContext servletContext) throws ServletException {
                servletContext.setSessionTrackingModes(Collections.singleton(SessionTrackingMode.COOKIE));
            }
        };
    }

    //这个方法就是configure SimpleUrlHandlerMapping(他就是根据url映射到文件的一个handlerMapping)
    //springboot的WebMvcAutoConfiguration，就会默认调用此方法来注入static,public,resources等目录作为资源目录
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("swagger-ui.html").addResourceLocations("classpath:/META-INF/resources/");
        registry.addResourceHandler("doc.html").addResourceLocations("classpath:/META-INF/resources/");
        registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
        //这个地方会导致springboot默认的四个固定地址配置失效，原理见WebMvcAutoConfiguration里面的addResourceHandlers方法，他会先判断是之前配置的地址已经覆盖了要加的地址，之前范围超过了要配制的就无视，不添加那几个默认地址
        //这里的./web/必须加正斜杠，不然当作文件处理了，会导致效果等同于./，可见new Url(new Url("./web"),"abc") == ./abc
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/templates/", "classpath:/public/");
//        + "file: webLocation, webAdminLocation);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedMethods("*").allowedOrigins("*").allowedHeaders("*");
    }

}
