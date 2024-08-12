package com.honeypot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.honeypot.entity.Admin;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 管理员表 Mapper 接口
 * </p>
 *
 * @author wangyuelin
 * @since 2021-02-23
 */
public interface AdminMapper extends BaseMapper<Admin> {
    Admin findByUsername(@Param("username") String username);
}
