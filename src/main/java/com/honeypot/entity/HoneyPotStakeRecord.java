package com.honeypot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author sys
 * @since 2024-08-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class HoneyPotStakeRecord implements Serializable {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String userAddress;

    private Integer tokenId;
    private Integer poolId;

    /**
     * 0:取消 1:已质押
     */
    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;


}
