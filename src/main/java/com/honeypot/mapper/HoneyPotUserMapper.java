package com.honeypot.mapper;

import com.honeypot.entity.HoneyPotUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
public interface HoneyPotUserMapper extends BaseMapper<HoneyPotUser> {

    HoneyPotUser selectByAddress(String address);

    HoneyPotUser selectByCode(String code);
}
