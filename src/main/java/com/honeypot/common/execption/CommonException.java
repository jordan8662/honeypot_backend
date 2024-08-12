package com.honeypot.common.execption;

import lombok.Data;

@Data
public class CommonException extends RuntimeException{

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
