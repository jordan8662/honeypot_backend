package com.honeypot.service;

import com.honeypot.entity.HoneyPotUser;
import com.baomidou.mybatisplus.extension.service.IService;
import com.honeypot.vo.UserInviteesVO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author sys
 * @since 2024-08-07
 */
public interface IHoneyPotUserService extends IService<HoneyPotUser> {


    UserInviteesVO inviteList(String address);

    String parentAddress(String user, String parentAddress);

    HoneyPotUser info(String address);

    void boundInviteCode(String address, String inviteCode);

    void stakeNft(String address);

    void unstakeNft(String address);
}
