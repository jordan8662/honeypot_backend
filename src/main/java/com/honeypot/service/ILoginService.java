package com.honeypot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.honeypot.entity.HoneyPotUser;
import com.honeypot.vo.SignVo;
import com.honeypot.vo.UserInviteesVO;
import com.honeypot.vo.UserLoginResVo;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
public interface ILoginService {

    String getNonce(String address);

    UserLoginResVo sign(SignVo signVo);
}
