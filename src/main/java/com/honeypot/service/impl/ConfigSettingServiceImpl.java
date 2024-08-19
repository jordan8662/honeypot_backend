package com.honeypot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.honeypot.entity.ConfigSetting;
import com.honeypot.mapper.ConfigSettingMapper;
import com.honeypot.service.IConfigSettingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author wyf
 * @since 2021-10-04
 */
@Slf4j
@Service
public class ConfigSettingServiceImpl extends ServiceImpl<ConfigSettingMapper, ConfigSetting> implements IConfigSettingService {

    private static HashMap<String, Integer> wssValueIndex = new HashMap<>();

    @Override
    public String getValueByCode(String code) {
        ConfigSetting byCode = this.getByCode(code);
        if (byCode != null) {
            return byCode.getValue();
        }
        return null;
    }

    @Override
    public ConfigSetting getByCode(String code) {
        ConfigSetting vo = this.baseMapper
                .selectOne(new QueryWrapper<ConfigSetting>().eq("code", code));
        return vo;
    }


}
