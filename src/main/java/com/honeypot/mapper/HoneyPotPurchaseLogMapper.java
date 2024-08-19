package com.honeypot.mapper;

import com.honeypot.entity.HoneyPotPurchaseLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;

import java.math.BigInteger;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
public interface HoneyPotPurchaseLogMapper extends BaseMapper<HoneyPotPurchaseLog> {

    Integer selectTotalQuantity();

    BigInteger selectLatestBlock(String chain);

    Boolean logsIsExist(@Param("chain") String chain,
                        @Param("blockNumber") BigInteger blockNumber,
                        @Param("logIndex") BigInteger logIndex);

    void updateLatestBlock(@Param("chain") String chain,@Param("currentBlock") BigInteger currentBlock);
}
