package com.honeypot.common;

public enum SettingCodeEnum {


  web3j_wss_matic("web3j_wss_matic","matic获取所有合约",ChainEnum.matic,"wss"),
  web3j_wss_ethereum("web3j_wss_ethereum","ethereum获取所有合约",ChainEnum.ethereum,"wss"),
  web3j_http_matic("web3j_http_matic","matic Http RPC",ChainEnum.matic,"http"),
  web3j_http_ethereum("web3j_http_ethereum","ethereum Http RPC",ChainEnum.ethereum,"http"),
  web3j_http_optimism("web3j_http_optimism","optimism Http RPC",ChainEnum.optimism,"http"),
  web3j_http_optimism_test("web3j_http_optimism_test","optimism Test Http RPC",ChainEnum.optimism_test,"http"),
  web3j_http_arbitrum("web3j_http_arbitrum","arbitrum Http RPC",ChainEnum.arbitrum,"http"),
  web3j_http_zora("web3j_http_zora","zora Http RPC",ChainEnum.zora,"http"),
  web3j_http_bsc("web3j_http_bsc","bsc Http RPC",ChainEnum.bsc,"http"),
  web3j_http_base("web3j_http_base","base Http RPC",ChainEnum.base,"http");

  private String code;

  private String name;

  private ChainEnum chainEnum;

  private String type;



  public static String getWssCodeByChainEnum(ChainEnum chainEnum){
    for(SettingCodeEnum enums:SettingCodeEnum.values()){
      if(chainEnum.equals(enums.chainEnum)&&enums.getType().equalsIgnoreCase("wss")){
        return enums.getCode();
      }
    }
    return null;
  }

  public static String getHttpCodeByChainEnum(ChainEnum chainEnum){
    for(SettingCodeEnum enums:SettingCodeEnum.values()){
      if(chainEnum.equals(enums.chainEnum)&&enums.getType().equalsIgnoreCase("http")){
        return enums.getCode();
      }
    }
    return null;
  }

  SettingCodeEnum(String code, String name, ChainEnum chainEnum, String type){
    this.code=code;
    this.name=name;
    this.chainEnum=chainEnum;
    this.type=type;
  }

  public String getType() {
    return type;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ChainEnum getChainEnum() {
    return chainEnum;
  }

  public void setChainEnum(ChainEnum chainEnum) {
    this.chainEnum = chainEnum;
  }


}
