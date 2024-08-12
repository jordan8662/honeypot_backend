//package com.honeypot.controller.admin;
//
//
//import com.atta.service.IAdminService;
//import com.atta.service.IConfigDictService;
//import com.atta.util.PageResult;
//import com.atta.vo.common.ResponseData;
//import com.atta.vo.req.admin.GetUserAccountsReq;
//import com.atta.vo.res.admin.GetAllUserDataRes;
//import com.atta.vo.res.admin.GetHallDataRes;
//import com.atta.vo.res.admin.GetUserAccountsRes;
//import com.atta.vo.res.admin.InitData;
//import org.apache.shiro.SecurityUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import springfox.documentation.annotations.ApiIgnore;
//
//import javax.validation.constraints.NotNull;
//
//@ApiIgnore
//@RequestMapping("admin/v1/api")
//@RestController
//public class AdminController {
//
//    @Autowired
//    private IConfigDictService dictService;
//
//    @Autowired
//    private IAdminService adminService;
//
//    @RequestMapping("init")
//    public InitData initData() {
//        return adminService.getInitData();
//    }
//
//    @GetMapping("getDict")
//    public ResponseData<String> getDict(@RequestParam("dictKey") @NotNull String dictKey) {
//        return dictService.getDict(dictKey);
//    }
//
//    @GetMapping("setDict")
//    public ResponseData setDict(@RequestParam("dictKey") @NotNull String dictKey, @RequestParam("val") String value) {
//        return dictService.setDict(dictKey, value);
//    }
//
//    @GetMapping("logout")
//    public ResponseData logout() {
//        SecurityUtils.getSubject().logout();
//        return ResponseData.success();
//    }
//
//
//    @PostMapping("getUserAccounts")
//    public ResponseData<PageResult<GetUserAccountsRes>> getUserAccounts(@RequestBody GetUserAccountsReq data) {
//        return ResponseData.success(adminService.getUserAccounts(data));
//    }
//
//    @GetMapping("getTotalUserData")
//    public ResponseData<GetAllUserDataRes> getTotalUserData() {
//        return ResponseData.success(adminService.getTotalUserData());
//    }
//
//    @GetMapping("getHallData")
//    public ResponseData<GetHallDataRes> getHallData() {
//        return ResponseData.success(adminService.getHallData());
//    }
//
//}
