package com.honeypot.mapper;

import com.honeypot.dto.UserStakeCountDTO;
import com.honeypot.entity.HoneyPotReleaseRecord;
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
 * @since 2024-08-16
 */
public interface HoneyPotReleaseRecordMapper extends BaseMapper<HoneyPotReleaseRecord> {

    BigDecimal selectTotalReleased(Integer poolId);

    void batchReleaseHoney(@Param("poolId") Integer poolId,
                           @Param("list") List<UserStakeCountDTO> userList);

    BigDecimal selectTotalReleasedByUser(String address);
}
