//package com.honeypot.controller.admin;
//
//
//import com.atta.service.IAdminUserService;
//import com.atta.util.PageResult;
//import com.atta.vo.common.ResponseData;
//import com.atta.vo.req.admin.user.ListReq;
//import com.atta.vo.res.admin.user.ListRes;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import javax.validation.constraints.NotNull;
//
///**
// * <p>
// * 用户表 前端控制器
// * </p>
// *
// * @author sys
// * @since 2022-05-28
// */
//@RestController
//@RequestMapping("/admin/page/user")
//public class AdminUserController {
//
//    @Autowired
//    private IAdminUserService userService;
//
//    @PostMapping("list")
//    public ResponseData<PageResult<ListRes>> list(@RequestBody ListReq req) {
//        return ResponseData.success(userService.adminList(req));
//    }
//
//    @GetMapping("update_status")
//    @ResponseBody
//    public ResponseData updateStatus(@RequestParam("uid") @NotNull Integer uid,
//                                     @RequestParam("status") @NotNull Integer status) {
//        userService.adminUpdateStatus(uid, status);
//        return ResponseData.success();
//    }
//}
//
