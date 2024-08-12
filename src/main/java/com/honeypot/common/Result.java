package com.honeypot.common;

import com.honeypot.common.execption.ExceptionCodeEnum;
import lombok.Data;

@Data
public class Result<T> {


    /**
     * 状态码，200成功
     */
    private String code;

    /**
     * 请求状态 true:成功，false:失败
     */
    private boolean success=true;

    /**
     * 失败信息
     */
    private String msg;

    /**
     * 返回数据
     */
    private T data;

    public Result(){};

    public Result(boolean success){
        this.code="200";
        this.success=success;
    }

    public Result(boolean success, String msg, T data){
        this.success=success;
        this.msg=msg;
        this.data=data;
    };

    public Result(String code, boolean success, String msg, T data){
        this.code=code;
        this.success=success;
        this.msg=msg;
        this.data=data;
    };

    public Result(ExceptionCodeEnum code, boolean success, String msg, T data){
        this.code=code.getCode();
        this.success=success;
        this.msg=msg;
        this.data=data;
    };

    public static<T> Result<T> success(T t){
        return new Result("200",true,"执行成功",t);
    }

    public static Result fail(String msg){return new Result(false,msg,null);}




}
