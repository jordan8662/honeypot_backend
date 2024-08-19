package com.honeypot.mapper;

import com.honeypot.entity.HoneyPotMintLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
public interface HoneyPotMintLogMapper extends BaseMapper<HoneyPotMintLog> {

    HoneyPotMintLog selectNewestBlock();

    List<Integer> selectUnStakedTokenId(String address);
}
