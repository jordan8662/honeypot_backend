package com.honeypot.common.execption;

import lombok.Data;
import lombok.Getter;

@Getter
public enum ExceptionCodeEnum {

    INVITE_CODE_IS_INVALID("n0001", "invite code not exist"),
    LOGIN_FAIL("n0002", "Wallet login verification failed"),
    NOT_LOGIN("n0003", "login timeout,please login again"),
    STAKE_NFT_NO_TOKEN_ID("n0004", "Stake NFT is empty"),
    STAKE_NFT_NO_POOL_ID("n0005", "Stake NFT pool is empty"),
    OPERATION_TOO_FREQUENTLY("n0006", "Operation too frequently"),
    PARAMETER_IS_INVALID("n0007", "Parameter is invalid"),
    INSUFFICIENT_FUNDS("n0008", "Insufficient funds"),
    INVALID_ADDRESS("n0009", "Invalid address");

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
