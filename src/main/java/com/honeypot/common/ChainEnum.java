package com.honeypot.common;



public enum ChainEnum {


  bsc("bsc"),
  matic("matic"),
  ethereum("ethereum"),
  rinkeby("rinkeby"),
  tezos("tezos"),
  flow("flow"),
  ronin("ronin"),
  arbitrum("arbitrum"),
  optimism("optimism"),
  optimism_test("optimism_test"),
  solana("solana"),
  avalanche("avalanche"),
  kusama("kusama"),
  polkadot("polkadot"),
  aptos("aptos"),
  base("base"),
  zora("zora"),
  gnosis("gnosis");
  private String value;



  private ChainEnum(String value){
      this.value=value;

  }

  public String getValue(){
      return value;
  }


  public static ChainEnum getType(String dataTypeCode){
    if(dataTypeCode.equalsIgnoreCase("matic")
    ||dataTypeCode.equalsIgnoreCase("polygon")||
        dataTypeCode.equalsIgnoreCase("polygon-pos")){
      dataTypeCode="matic";
    }
    for(ChainEnum enums:ChainEnum.values()){
      if(enums.value.equals(dataTypeCode)){
        return enums;
      }
    }
    return null;
  }

}
