//package com.honeypot.controller.admin;
//
//
//import com.atta.service.IAdminService;
//import com.atta.vo.common.ResponseData;
//import com.atta.vo.res.admin.AuthTreeUnit;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import springfox.documentation.annotations.ApiIgnore;
//
//import java.util.List;
//
//@RestController
//@RequestMapping(path = "/admin/v1/api/auth")
//public class AdminAuthController {
//
//    @Autowired
//    private IAdminService adminService;
//
//    @GetMapping("tree")
//    public ResponseData<List<AuthTreeUnit>> tree(@RequestParam("uid") Long userId){
//        return ResponseData.success(adminService.tree(userId));
//    }
//}
