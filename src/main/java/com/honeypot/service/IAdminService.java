//package com.honeypot.service;
//
//import com.atta.entity.Admin;
//import com.atta.util.PageResult;
//import com.atta.vo.req.admin.GetUserAccountsReq;
//import com.atta.vo.res.admin.*;
//import com.baomidou.mybatisplus.extension.service.IService;
//
//import java.util.List;
//
///**
// * <p>
// * 服务类
// * </p>
// *
// * @author wangyuelin
// * @since 2021-02-23
// */
//public interface IAdminService extends IService<Admin> {
//    List<AuthTreeUnit> tree(Long userId);
//
//    InitData getInitData();
//
//    PageResult<GetUserAccountsRes> getUserAccounts(GetUserAccountsReq data);
//
//    GetAllUserDataRes getTotalUserData();
//
//    GetHallDataRes getHallData();
//
//}
