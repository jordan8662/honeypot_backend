package com.honeypot.service.impl;

import com.honeypot.vo.HoneyPurchaseInfoVO;
import com.honeypot.entity.HoneyPotRelease;
import com.honeypot.mapper.HoneyPotPurchaseLogMapper;
import com.honeypot.mapper.HoneyPotReleaseMapper;
import com.honeypot.service.IHoneyPotReleaseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
@Service
public class HoneyPotReleaseServiceImpl extends ServiceImpl<HoneyPotReleaseMapper, HoneyPotRelease> implements IHoneyPotReleaseService {

    @Autowired
    HoneyPotReleaseMapper honeyPotReleaseMapper;
    @Autowired
    HoneyPotPurchaseLogMapper honeyPotPurchaseLogMapper;
    @Override
    public HoneyPurchaseInfoVO info() {

        HoneyPurchaseInfoVO honeyPurchaseInfoDTO = new HoneyPurchaseInfoVO();
        //查询已售卖总数
        Integer totalQuantity = honeyPotPurchaseLogMapper.selectTotalQuantity();
        //查询当前所有等级
        List<HoneyPotRelease> honeyPotReleases = honeyPotReleaseMapper.selectList(null);

        honeyPurchaseInfoDTO.setHoneyPotReleases(honeyPotReleases);
        honeyPurchaseInfoDTO.setSalesQuantity(totalQuantity);
        return honeyPurchaseInfoDTO;

    }
}
