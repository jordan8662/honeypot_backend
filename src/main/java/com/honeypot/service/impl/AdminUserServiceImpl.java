//package com.honeypot.service.impl;
//
//import com.atta.entity.User;
//import com.atta.mapper.AdminUserMapper;
//import com.atta.service.IAdminUserService;
//import com.atta.util.PageResult;
//import com.atta.util.PageUtils;
//import com.atta.vo.req.admin.user.ListReq;
//import com.atta.vo.res.admin.user.ListRes;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import org.springframework.stereotype.Service;
//
///**
// * <p>
// * 用户表 服务实现类
// * </p>
// *
// * @author sys
// * @since 2022-05-28
// */
//@Service
//public class AdminUserServiceImpl extends ServiceImpl<AdminUserMapper, User> implements IAdminUserService {
//
//    @Override
//    public PageResult<ListRes> adminList(ListReq req) {
//        Page page = PageUtils.convertToPage(req);
//        return PageUtils.convertToResult(this.baseMapper.listForAdmin(page, req));
//    }
//
//    @Override
//    public int adminUpdateStatus(Integer userId, Integer status) {
//        User user = this.baseMapper.selectById(userId);
//        if (null != user) {
//            user.setStatus(status);
//            return this.baseMapper.updateById(user);
//        }
//        return 0;
//    }
//}
