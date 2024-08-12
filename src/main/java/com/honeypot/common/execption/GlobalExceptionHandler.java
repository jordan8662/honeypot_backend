package com.honeypot.common.execption;

import com.honeypot.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ResponseBody
    @ExceptionHandler(Exception.class)
    public Result globalException(HttpServletResponse response, Exception ex){
        log.error("异常",ex);
        if(ex instanceof CommonException){
            Result result = new Result(((CommonException) ex).getCode(),false,ex.getMessage()
                ,null);
            return result;
        }
        Result result = new Result(false,ex.getMessage()
                ,null);
        return result;
    }
}
