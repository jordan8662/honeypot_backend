package com.honeypot.config;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.RemovalListener;
import com.honeypot.anno.SubmitLimit;
import com.honeypot.common.execption.CommonException;
import com.honeypot.common.execption.ExceptionCodeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
public class SubmitLimitInterceptor implements HandlerInterceptor {

    private final Cache<String, Cache<String, AtomicInteger>> methodCache;

    public SubmitLimitInterceptor() {
        this.methodCache = CacheBuilder.newBuilder()
                .expireAfterAccess(10, TimeUnit.MINUTES)
                .maximumSize(1000) // 设置最大缓存项数
                .removalListener((RemovalListener<String, Cache<String, AtomicInteger>>) notification -> {
                    log.warn("Method cache evicted: {}", notification.getKey());
                    // 可以在这里添加额外的处理逻辑
                })
                .build();
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (handler instanceof HandlerMethod) {
            HandlerMethod hm = (HandlerMethod) handler;
            SubmitLimit accessLimit = hm.getMethodAnnotation(SubmitLimit.class);
            if (accessLimit == null) {
                return true;
            }

            long seconds = accessLimit.seconds();
            int maxCount = accessLimit.maxCount();

            String methodKey = hm.getMethod().toString();
            Cache<String, AtomicInteger> accessCache = methodCache.get(methodKey, () ->
                    CacheBuilder.newBuilder()
                            .expireAfterWrite(seconds, TimeUnit.SECONDS)
                            .build()
            );

            String key = generateKey(request);

            AtomicInteger count = accessCache.get(key, () -> new AtomicInteger(0));
            if (count.incrementAndGet() > maxCount) {
                throw new CommonException(ExceptionCodeEnum.OPERATION_TOO_FREQUENTLY);
            }
        }
        return true;
    }

    private String generateKey(HttpServletRequest request) {
        // 实现生成唯一键的逻辑，例如使用用户ID或IP地址
        // 这里仅作示例，实际使用时应根据具体需求实现
        return request.getRemoteAddr();
    }
}