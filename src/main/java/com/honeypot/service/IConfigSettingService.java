package com.honeypot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.honeypot.common.ChainEnum;
import com.honeypot.entity.ConfigSetting;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author wyf
 * @since 2021-10-04
 */
public interface IConfigSettingService extends IService<ConfigSetting> {

        String getValueByCode(String code);

        ConfigSetting getByCode(String code);

        }
