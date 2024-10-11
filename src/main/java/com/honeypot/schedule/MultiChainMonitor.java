package com.honeypot.schedule;

import com.blockchain.tools.eth.codec.EthAbiCodecTool;
import com.blockchain.tools.eth.contract.template.ERC721Contract;
import com.blockchain.tools.eth.contract.util.EthContractUtil;
import com.blockchain.tools.eth.contract.util.model.SendModel;
import com.blockchain.tools.eth.contract.util.model.SendResultModel;
import com.honeypot.common.ChainEnum;
import com.honeypot.entity.HoneyPotPurchaseLog;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.mapper.HoneyPotUserMapper;
import com.honeypot.service.IHoneyPotPurchaseLogService;
import com.honeypot.util.InviteCodeGenerator;
import com.honeypot.util.Web3jFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.web3j.abi.FunctionReturnDecoder;
import org.web3j.abi.TypeReference;
import org.web3j.abi.Utils;
import org.web3j.abi.datatypes.Address;
import org.web3j.abi.datatypes.Bool;
import org.web3j.abi.datatypes.Type;
import org.web3j.abi.datatypes.Utf8String;
import org.web3j.abi.datatypes.generated.Uint256;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameter;
import org.web3j.protocol.core.DefaultBlockParameterNumber;
import org.web3j.protocol.core.methods.request.EthFilter;
import org.web3j.protocol.core.methods.response.EthBlock;
import org.web3j.protocol.core.methods.response.EthLog;
import org.web3j.protocol.core.methods.response.EthSendTransaction;
import org.web3j.protocol.core.methods.response.Log;
import org.web3j.utils.Convert;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
public class MultiChainMonitor {

    @Value("${contract.honeypot}")
    private String nftAddress;
    @Value("${contract.purchaseOnBase}")
    private String purchaseContractOnBase;
    @Value("${contract.purchaseOnETH}")
    private String purchaseContractOnETH;
    @Value("${contract.purchaseOnBNB}")
    private String purchaseContractOnBNB;
    @Value("${contract.owner}")
    private String owner;
    @Value("${contract.privateKey}")
    private String privateKey;
    @Value("${contract.chainIdOnBase}")
    private long chainIdOnBase;
    @Value("${contract.chainIdOnETH}")
    private long chainIdOnETH;
    @Value("${contract.chainIdOnBNB}")
    private long chainIdOnBNB;


    @Autowired
    private Web3jFactory web3jFactory;
    @Autowired
    private IHoneyPotPurchaseLogService honeyPotPurchaseLogService;
    @Autowired
    private HoneyPotUserMapper honeyPotUserMapper;

    @Scheduled(fixedDelay = 5 * 1000)
    public void syncData() throws Exception {

        purchaseLog("bsc");
        purchaseLog("base");
        purchaseLog("ethereum");
    }

    //监听用户购买NFT的log，入库
    public void purchaseLog(String chain) throws Exception {

        log.info("启动监听用户JOB: "+chain);
        Web3j web3jOnBNB =web3jFactory.getWeb3jHttp(ChainEnum.bsc);
        Web3j web3jOnBase =web3jFactory.getWeb3jHttp(ChainEnum.base);
        String purchaseContract = "";
        switch (chain) {
            case "base":
                purchaseContract = purchaseContractOnBase;
                break;
            case "ethereum":
                purchaseContract = purchaseContractOnETH;
                break;
            case "bsc":
                purchaseContract = purchaseContractOnBNB;
                break;
            default:
                break;
        }

        Web3j web3j =web3jFactory.getWeb3jHttp(ChainEnum.getType(chain));
        //查询表中最新的数据，进行监听，每次监听最新

        BigInteger startBlock = honeyPotPurchaseLogService.selectNewestBlock(chain);
        BigInteger latestBlock = web3j.ethBlockNumber().send().getBlockNumber();
        EthFilter filter = new EthFilter(
                DefaultBlockParameter.valueOf(startBlock),
                DefaultBlockParameter.valueOf(latestBlock),
                purchaseContract
        );
        filter.addSingleTopic("0x3872eeb3e06e41781932b277811a28ab4076e433b2d86a7f1414a7cc52d2ebc2");
        EthLog send = web3j.ethGetLogs(filter).send();
        List<EthLog.LogResult> logs = send.getLogs();
        BigInteger currentBlock = startBlock;
        try {
            if (logs == null || logs.size() == 0) {
                honeyPotPurchaseLogService.updateLatestBlock(chain, BigInteger.add(currentBlock, BigInteger.ONE));
                return;
            }
            for (EthLog.LogResult logResult : logs) {
                Log logData = (Log) logResult;
                BigInteger logIndex = logData.getLogIndex();
                BigInteger blockNumber = logData.getBlockNumber();
                if(blockNumber.compareTo(startBlock)==0){
                   //判断该log是否入库
                    Boolean exist = honeyPotPurchaseLogService.logsIsExist(chain, blockNumber, logIndex);
                    if(exist){
                        continue;
                    }
                }
                currentBlock = blockNumber;
                EthBlock ethBlock = web3j.ethGetBlockByNumber(
                        new DefaultBlockParameterNumber(blockNumber),
                        false).send();
                BigInteger timestamp = ethBlock.getBlock().getTimestamp();
                log.info("发现用户购买NFT的log，hash:{},chain:{}",logData.getTransactionHash(),chain);
                List<String> topics = logData.getTopics();
                String buyer = new Address(topics.get(1)).getValue() ;
                String effectiveReferrer = new Address(topics.get(3)).getValue();
                List<Type> decoded = parseLogData(logData.getData());
                BigInteger quantity = ((Uint256) decoded.get(0)).getValue();
                BigInteger totalPrice = ((Uint256) decoded.get(1)).getValue();
                String symbol = ((Utf8String) decoded.get(2)).getValue();
                //判断是否有上级
                boolean hasReferrer = !effectiveReferrer.equals("0x0000000000000000000000000000000000000000");
                //给用户发送NFT
                sendNft(buyer, quantity);
                //跨链同步状态
                if(chain.equals("ethereum")){
                    syncBNB(buyer, web3jOnBNB, effectiveReferrer, hasReferrer);
                    syncBase(hasReferrer, buyer, web3jOnBase, effectiveReferrer);
                }else if(chain.equals("bsc")){
                    syncBase(hasReferrer, buyer, web3jOnBase, effectiveReferrer);
                }else {
                    syncBNB(buyer, web3jOnBNB, effectiveReferrer, hasReferrer);
                }
                HoneyPotPurchaseLog honeyPotPurchaseLog = new HoneyPotPurchaseLog();
                honeyPotPurchaseLog.setChain(chain);
                honeyPotPurchaseLog.setTxHash(logData.getTransactionHash());
                honeyPotPurchaseLog.setBuyer(buyer);
                honeyPotPurchaseLog.setReferrer(effectiveReferrer);
                honeyPotPurchaseLog.setQuantity(quantity.intValue());
                //格式化金额
                BigDecimal formatTotalPrice;
                if(symbol.equals("ETH")|| chain.equals("bsc")){
                    formatTotalPrice = Convert.fromWei(totalPrice.toString(), Convert.Unit.ETHER);
                }else {
                    formatTotalPrice = Convert.fromWei(totalPrice.toString(), Convert.Unit.MWEI);
                }
                honeyPotPurchaseLog.setTotalPrice(formatTotalPrice);
                //默认返佣比例是10%
                if(hasReferrer){
                    honeyPotPurchaseLog.setReferrerReward(formatTotalPrice.multiply(BigDecimal.valueOf(0.1)));
                }else {
                    honeyPotPurchaseLog.setReferrerReward(BigDecimal.ZERO);
                }
                honeyPotPurchaseLog.setTokenType(symbol);
                honeyPotPurchaseLog.setLogIndex(logIndex);
                honeyPotPurchaseLog.setBlockNumber(blockNumber);
                honeyPotPurchaseLog.setBlockTimestamp(timestamp);
                honeyPotPurchaseLogService.save(honeyPotPurchaseLog);
                //判断用户是否有邀请码，没有则生成邀请码&&更新邀请关系
                updateUserData(buyer, effectiveReferrer);

            }
        } catch (Exception e) {
            log.error("遍历Logs error:{}",e);
            honeyPotPurchaseLogService.updateLatestBlock(chain, currentBlock);
            return;
        }
        honeyPotPurchaseLogService.updateLatestBlock(chain, latestBlock);

    }

    private void syncBase(boolean hasReferrer, String buyer, Web3j web3jOnBase, String effectiveReferrer) throws Exception {
        if(hasReferrer){
            Boolean hasReferrerOnBase = hasReferrerOnChain(buyer, purchaseContractOnBase, web3jOnBase);
            if(!hasReferrerOnBase){
                updateReferrer(buyer, effectiveReferrer,purchaseContractOnBase,chainIdOnBase, web3jOnBase);
            }
        }
    }

    private void syncBNB(String buyer, Web3j web3jOnBNB, String effectiveReferrer, boolean hasReferrer) throws Exception {
        //判断bsc链上是否存入已mint状态
        Boolean hasMintedOnChain = hasMintedOnChain(buyer, web3jOnBNB);
        if(!hasMintedOnChain){
            updateReferrer(buyer, effectiveReferrer,purchaseContractOnBNB,chainIdOnBNB, web3jOnBNB);
        }else if(hasReferrer){
            //同步bsc
            Boolean hasReferrerOnBNB = hasReferrerOnChain(buyer, purchaseContractOnBNB, web3jOnBNB);
            if(!hasReferrerOnBNB){
                updateReferrer(buyer, effectiveReferrer,purchaseContractOnBNB,chainIdOnBNB, web3jOnBNB);
            }

        }
    }

    private void updateReferrer(String buyer, String effectiveReferrer, String purchaseContract, long chainId, Web3j web3j) throws Exception {

        EthContractUtil ethContractUtil = EthContractUtil.builder(web3j);
        SendModel sendModel = SendModel.builder()
                .setSenderAddress(owner)
                .setPrivateKey(privateKey)
                .setToAddress(purchaseContract)
                .setGasLimit(BigInteger.valueOf(500000))
                .setChainId(chainId);
        // Write data to the contract
        SendResultModel sendResultModel = ethContractUtil.sendRawTransaction(
                sendModel,
                EthAbiCodecTool.getInputData(
                        "updateReferrer",
                        new Address(buyer),
                        new Address(effectiveReferrer)
                )
        );
        EthSendTransaction ethSendTransaction = sendResultModel.getEthSendTransaction();
        if(ethSendTransaction.hasError()){
            log.error("updateReferrer error:{}",ethSendTransaction.getError().getMessage());
        }else {
            log.info("updateReferrer 成功，hash:{},chainId:{}",ethSendTransaction.getTransactionHash(),chainId);
        }
    }

    /**
     * 目前只针对BSC链做判断，eth跳过，base链根据nft balance判断
     * @param buyer
     * @param web3j
     * @throws Exception
     */
    private Boolean hasMintedOnChain(String buyer,Web3j web3j) throws Exception {

        EthContractUtil ethContractUtil = EthContractUtil.builder(web3j);
        //先判断当前是否有邀请人
        List<Type> result = ethContractUtil.select(
                purchaseContractOnBNB,
                EthAbiCodecTool.getInputData(
                        "mintedAddress",
                        new Address(buyer)
                ),
                new TypeReference<Bool>() {
                }
        );
        return (Boolean)result.get(0).getValue();
    }

    public Boolean hasReferrerOnChain(String buyer,String purchaseContract, Web3j web3j) {
        EthContractUtil ethContractUtil = EthContractUtil.builder(web3j);
        List<Type> result = null;
        try {
            //先判断当前是否有邀请人
            result = ethContractUtil.select(
                    purchaseContract,
                    EthAbiCodecTool.getInputData(
                            "userReferrer",
                            new Address(buyer)
                    ),
                    new TypeReference<Address>() {}
            );
        } catch (Exception e) {
            log.error("hasReferrerOnChain error",e);
            return false;
        }
        String referrerOnChain = (String)result.get(0).getValue();

        return !referrerOnChain.equals("0x0000000000000000000000000000000000000000");
    }

    private void sendNft(String buyer, BigInteger quantity) throws Exception {

        Web3j web3jOnBase =web3jFactory.getWeb3jHttp(ChainEnum.base);
        String inputData = EthAbiCodecTool.getInputData(
                "batchMint", // 方法名
                new Address(buyer), // 参数1
                new Uint256(quantity) // 参数2
        );
        SendModel sendModel = SendModel.builder()
                .setSenderAddress(owner)
                .setChainId(chainIdOnBase)
                .setPrivateKey(privateKey)
                .setGasLimit(BigInteger.valueOf(750000));
        SendResultModel sendResultModel = ERC721Contract.builder(web3jOnBase, nftAddress).otherTransaction(sendModel, inputData);
        EthSendTransaction ethSendTransaction = sendResultModel.getEthSendTransaction();// 发送交易后的结果
        if(ethSendTransaction.hasError()){
            log.error("mint error:{}",ethSendTransaction.getError().getMessage());
        }else {
            log.info("mint success,txHash:{}",ethSendTransaction.getTransactionHash());
        }
    }

    private void updateUserData(String buyer, String effectiveReferrer) {

        boolean hasReferrer = !effectiveReferrer.equals("0x0000000000000000000000000000000000000000");
        HoneyPotUser user = honeyPotUserMapper.selectByAddress(buyer);
        if(user == null){
            String inviteCode = InviteCodeGenerator.generate();
            user = new HoneyPotUser();
            user.setUserAddress(buyer);
            user.setInviteCode(inviteCode);
            if(hasReferrer) {
                user.setRelationFixed(1);
                user.setParentAddress(effectiveReferrer);
            }
            honeyPotUserMapper.insert(user);
        }else {
            boolean needsUpdate = false;
            if(user.getInviteCode() == null){
                String inviteCode = InviteCodeGenerator.generate();
                user.setInviteCode(inviteCode);
                needsUpdate = true;
            }
            if(user.getRelationFixed()==0 && hasReferrer){
                user.setRelationFixed(1);
                user.setParentAddress(effectiveReferrer);
                needsUpdate = true;
            }
            if(needsUpdate){
                honeyPotUserMapper.updateById(user);
            }
        }
    }


    private static List<Type> parseLogData(String data) {
        // Define the expected types in the data field
        List<TypeReference<?>> parameterTypes = Arrays.<TypeReference<?>>asList(
                new TypeReference<Uint256>() {},
                new TypeReference<Uint256>() {},
                new TypeReference<Utf8String>() {}
        );
        List<TypeReference<Type>> convertP = Utils.convert(parameterTypes);
        // Decode the data
        List<Type> decoded = FunctionReturnDecoder.decode(data, convertP);
        return decoded;
    }
}
