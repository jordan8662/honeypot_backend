package com.honeypot.anno;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SubmitLimit {

    long seconds() ;
    int maxCount();
}