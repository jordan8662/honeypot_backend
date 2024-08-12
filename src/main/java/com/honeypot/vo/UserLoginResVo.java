package com.honeypot.vo;

import lombok.Data;

@Data
public class UserLoginResVo {


  private String address;

  private String inviteCode;

  private String jwtToken;
}
