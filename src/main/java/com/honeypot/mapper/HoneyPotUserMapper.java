package com.honeypot.mapper;

import com.honeypot.dto.UserStakeCountDTO;
import com.honeypot.entity.HoneyPotUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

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

    void batchUpdateBalance(@Param("list") List<UserStakeCountDTO> userList);

    void updateBalance(String address, BigDecimal quantity);
}
