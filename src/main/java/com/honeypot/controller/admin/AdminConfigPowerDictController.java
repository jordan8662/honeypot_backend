//package com.honeypot.controller.admin;
//
//import com.atta.entity.ConfigFreeUserRights;
//import com.atta.entity.ConfigGlobalRights;
//import com.atta.entity.ConfigMemberRights;
//import com.atta.entity.ConfigPremiumMemberRights;
//import com.atta.service.IConfigPowerDictService;
//import com.atta.vo.common.ResponseData;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.*;
//import springfox.documentation.annotations.ApiIgnore;
//
//@ApiIgnore
//@Controller
//@RequestMapping("admin/power/config")
//public class AdminConfigPowerDictController {
//    @Autowired
//    private IConfigPowerDictService powerDictService;
//
//    @GetMapping("get_config/{key}")
//    @ResponseBody
//    public ResponseData<Object> getConfig(@PathVariable("key") String key) {
//        Class clazz = null;
//        if ("global_rights".equalsIgnoreCase(key)) {
//            clazz = ConfigGlobalRights.class;
//        } else if ("free_user_rights".equalsIgnoreCase(key)) {
//            clazz = ConfigFreeUserRights.class;
//        } else if ("member_rights".equalsIgnoreCase(key)) {
//            clazz = ConfigMemberRights.class;
//        } else if ("premium_member_rights".equalsIgnoreCase(key)) {
//            clazz = ConfigPremiumMemberRights.class;
//        }
//        Object classConfig = powerDictService.getClassConfig(clazz, key);
//        return ResponseData.success(classConfig);
//    }
//
//    @PostMapping("update_config")
//    @ResponseBody
//    public ResponseData<Object> updateConfig(@RequestParam String content, @RequestParam String key) {
//        Class clazz = null;
//        if ("global_rights".equalsIgnoreCase(key)) {
//            clazz = ConfigGlobalRights.class;
//        } else if ("free_user_rights".equalsIgnoreCase(key)) {
//            clazz = ConfigFreeUserRights.class;
//        } else if ("member_rights".equalsIgnoreCase(key)) {
//            clazz = ConfigMemberRights.class;
//        } else if ("premium_member_rights".equalsIgnoreCase(key)) {
//            clazz = ConfigPremiumMemberRights.class;
//        }
//        powerDictService.updateClassConfig(clazz, key, content);
//        return ResponseData.success();
//    }
//
//}
