package com.honeypot.mapper;

import com.honeypot.dto.UserStakeCountDTO;
import com.honeypot.entity.HoneyPotStakeRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author sys
 * @since 2024-08-16
 */
public interface HoneyPotStakeRecordMapper extends BaseMapper<HoneyPotStakeRecord> {

    Integer selectStakeCount(Integer poolId);

    Integer selectStakeCountByUser(@Param("address") String address,@Param("poolId") Integer poolId);

    void stakeNft(@Param("address") String address,
                  @Param("poolId") Integer poolId,
                  @Param("tokenId") Integer tokenId);

    void unstakeNft(String address);

    List<UserStakeCountDTO> selectStakeUserList(Integer poolId);
}
