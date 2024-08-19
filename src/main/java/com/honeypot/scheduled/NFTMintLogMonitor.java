package com.honeypot.scheduled;

import com.honeypot.common.ChainEnum;
import com.honeypot.entity.HoneyPotMintLog;
import com.honeypot.entity.HoneyPotRelease;
import com.honeypot.mapper.HoneyPotMintLogMapper;
import com.honeypot.mapper.HoneyPotReleaseMapper;
import com.honeypot.util.Web3jFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.web3j.abi.datatypes.Address;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameter;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.methods.request.EthFilter;
import org.web3j.protocol.core.methods.response.EthLog;
import org.web3j.protocol.core.methods.response.Log;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class NFTMintLogMonitor {

    @Autowired
    private Web3jFactory web3jFactory;
    @Autowired
    private HoneyPotMintLogMapper nftMintLogMapper;
    @Value("${contract.honeypot}")
    private String nftAddress;
    @Autowired
    private HoneyPotReleaseMapper honeyPotReleaseMapper;


    @Scheduled(fixedDelay = 5 * 1000)
    public void  fetchEvent() throws IOException {


        log.info("NFT mint监听启动....");
        Web3j web3j = web3jFactory.getWeb3jHttp(ChainEnum.base);
        //查询表中最新的数据，进行监听，每次监听最新
        HoneyPotMintLog newestItem = nftMintLogMapper.selectNewestBlock();
        Integer newestTokenId;
        BigInteger newestBlock;
        if(newestItem == null){
            newestTokenId  = 0;
            newestBlock = BigInteger.ZERO;
        }else {
            newestTokenId  = newestItem.getTokenId();;
            newestBlock = newestItem.getBlockNumber();;
        }
        EthFilter filter = new EthFilter(
                DefaultBlockParameter.valueOf(newestBlock),
                DefaultBlockParameterName.LATEST,
                nftAddress
        );
        filter.addSingleTopic("0xddf252ad1be2c89b69c2b068fc378daa952ba7f163c4a11628f55a4df523b3ef");
        EthLog send = web3j.ethGetLogs(filter).send();
        List<EthLog.LogResult> logs = send.getLogs();
        List<HoneyPotRelease> honeyPotReleasesList = new ArrayList<>();
        if(!logs.isEmpty()){
            //查询honey释放额度
            honeyPotReleasesList = honeyPotReleaseMapper.selectList(null);
        }
        for (EthLog.LogResult logResult : logs) {
            Log logData = (Log) logResult;
            List<String> topics = logData.getTopics();
            Integer tokenId = new BigInteger(topics.get(3).substring(2), 16).intValue();
            if(tokenId <= newestTokenId){
                continue;
            }
            HoneyPotMintLog nftMintLog = new HoneyPotMintLog();
            nftMintLog.setUserAddress(new Address(topics.get(2)).toString());
            nftMintLog.setTokenId(tokenId);
            nftMintLog.setTxHash(logData.getTransactionHash());
            nftMintLog.setBlockNumber(logData.getBlockNumber());
            //发放蜜蜂数量
            BigDecimal totalQuantity = new BigDecimal(0);
            for (HoneyPotRelease honeyPotRelease : honeyPotReleasesList) {
                if(tokenId >= honeyPotRelease.getMin() && tokenId <= honeyPotRelease.getMax()){
                    totalQuantity = honeyPotRelease.getQuantityPerNft();
                    break;
                }
            }
            nftMintLog.setHoney(totalQuantity);
            nftMintLogMapper.insert(nftMintLog);
        }
    }
}
