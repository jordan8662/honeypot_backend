package com.honeypot.common.execption;

import lombok.Data;
import lombok.Getter;

@Getter
public enum ExceptionCodeEnum {

    invite_code_is_invalid("n0001", "invite code not exist"),
    login_fail("n0002", "Wallet login verification failed"),
    not_login("n0003", "login timeout,please login again");

    private String code;

    private String name;

    ExceptionCodeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Data
    public static class CommonException extends RuntimeException{

      private ExceptionCodeEnum code;

      private String message;

      public CommonException(){}

      public CommonException(ExceptionCodeEnum code){
        this.code=code;
        this.message=code.getName();
      }

      public CommonException(ExceptionCodeEnum code, String message){
        this.code=code;
        this.message=code.getName()+","+message;
      }

    }
}
