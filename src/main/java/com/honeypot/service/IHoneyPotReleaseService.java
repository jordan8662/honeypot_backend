package com.honeypot.service;

import com.honeypot.vo.HoneyPurchaseInfoVO;
import com.honeypot.entity.HoneyPotRelease;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
public interface IHoneyPotReleaseService extends IService<HoneyPotRelease> {

    HoneyPurchaseInfoVO info();
}
