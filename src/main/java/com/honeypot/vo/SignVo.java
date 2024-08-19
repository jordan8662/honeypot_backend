package com.honeypot.vo;

import lombok.Data;

@Data
public class SignVo {

  /**
   * metaMask地址
   */
  private String address;
  /**
   * getNonce接口返回none
   */
  private String nonce;
  /**
   * 前端签名后字符串
   */
  private String signature;

  private String message;

  private String domain;


  private String inviteCode;
}
