package com.honeypot.util;

import com.honeypot.common.ChainEnum;
import com.honeypot.common.SettingCodeEnum;
import com.honeypot.service.IConfigSettingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class Web3jFactory {


  @Autowired
  private IConfigSettingService configSettingService;

  private Map<String,Web3j> web3j_http_client=new ConcurrentHashMap<>();



  public  Web3j getWeb3jHttp(ChainEnum chainEnum){
      if(web3j_http_client.get(chainEnum.getValue())==null){
        return initWeb3jHttp(chainEnum);
      }
    return web3j_http_client.get(chainEnum.getValue());
  }

  private Web3j initWeb3jHttp(ChainEnum chainEnum){
    String web3j_rpc = configSettingService.getValueByCode(SettingCodeEnum.getHttpCodeByChainEnum(chainEnum));
    Web3j web3j = Web3j.build(new HttpService(web3j_rpc));
    web3j_http_client.put(chainEnum.getValue(),web3j);
    return web3j;
  }



  public Boolean clearWeb3jHttpClient(){
    web3j_http_client.clear();
    return true;
  }




}
