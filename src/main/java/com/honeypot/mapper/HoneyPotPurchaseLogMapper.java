package com.honeypot.mapper;

import com.honeypot.entity.HoneyPotPurchaseLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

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
}
