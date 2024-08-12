//package com.honeypot.service.impl;
//
//
//import com.atta.entity.Admin;
//import com.atta.exception.BusinessException;
//import com.atta.mapper.AdminMapper;
//import com.atta.mapper.UserMapper;
//import com.atta.service.IAdminService;
//import com.atta.util.InitUtil;
//import com.atta.util.PageResult;
//import com.atta.util.PageUtils;
//import com.atta.vo.req.admin.GetUserAccountsReq;
//import com.atta.vo.res.admin.*;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.apache.shiro.SecurityUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDate;
//import java.util.*;
//import java.util.function.Predicate;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//
///**
// * <p>
// * 服务实现类
// * </p>
// *
// * @author wangyuelin
// * @since 2021-02-23
// */
//@Slf4j
//@Service
//public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements IAdminService {
//
//    @Autowired
//    private UserMapper userMapper;
//
//    @Override
//    public List<AuthTreeUnit> tree(Long userId) {
//        Admin admin = baseMapper.selectById(userId);
//        if (admin == null) {
//            return buildAuthTree(InitUtil.initData.getMenuInfo(), new ArrayList<>());
//        }
//
//        if (isAdmin(admin)) {
//            throw new BusinessException("admin拥有所有全限");
//        }
//
//        return buildAuthTree(InitUtil.initData.getMenuInfo(), calPerms(admin, true));
//    }
//
//    @Override
//    public InitData getInitData() {
//        String username = (String) SecurityUtils.getSubject().getPrincipals().getPrimaryPrincipal();
//        Admin admin = baseMapper.findByUsername(username);
//        if (admin == null) {
//            throw new BusinessException("当前管理员不存在！");
//        }
//
//        InitData initData1 = InitUtil.initData;
//        InitData initData = new InitData();
//        Pattern pattern = Pattern.compile("[0-9]*");
//        Matcher isNum = pattern.matcher(username);
//        InitData.HomeInfo homeInfo = new InitData().new HomeInfo();
//        if (isNum.matches()) {
//            homeInfo.setHref("");
//            homeInfo.setTitle("ATTA数据中心");
//        } else {
//            homeInfo = initData1.getHomeInfo();
//        }
//
//        initData.setHomeInfo(homeInfo);
//        initData.setLogoInfo(initData1.getLogoInfo());
//        if (isAdmin(admin)) {
//            initData.setMenuInfo(initData1.getMenuInfo());
//        } else {
//            initData.setMenuInfo(createNewMenus(initData1.getMenuInfo(), calPerms(admin, false)));
//        }
//
//        return initData;
//    }
//
//    @Override
//    public PageResult<GetUserAccountsRes> getUserAccounts(GetUserAccountsReq data) {
//        Page page = PageUtils.convertToPage(data);
//        Page<GetUserAccountsRes> userAccounts = userMapper.getUserAccounts(page, data.getIdOrMobile(), data.getName());
//        return PageUtils.convertToResult(userAccounts);
//    }
//
//    @Transactional
//    @Override
//    public GetAllUserDataRes getTotalUserData() {
//        GetAllUserDataRes res = new GetAllUserDataRes();
//        return res;
//    }
//
//    @Transactional
//    @Override
//    public GetHallDataRes getHallData() {
//        GetHallDataRes res = new GetHallDataRes();
//        LocalDate date = LocalDate.now();
//        res.setTotalRegUserCount(userMapper.count());
//        res.setTodayRegUserCount(userMapper.regCount(date));
//        return res;
//    }
//
//
//    private List<InitData.MenuInfo> createNewMenus(List<InitData.MenuInfo> menuInfos, List<String> calPerms) {
//        return InitUtil.copyMenuWithFilter(menuInfos, new Predicate<InitData.MenuInfo>() {
//            @Override
//            public boolean test(InitData.MenuInfo menuInfo) {
//                return calPerms.contains(menuInfo.getId());
//            }
//        });
//    }
//
//    private List<String> calPerms(Admin admin, boolean onlyLeaf) {
//        if (admin == null) {
//            return new ArrayList<>();
//        }
//        String menuPermissions = onlyLeaf ? admin.getMenuPermissions() : admin.getAllMenuPermissions();
//        List<String> perms = Collections.emptyList();
//        if (menuPermissions != null) {
//            perms = Arrays.asList(StringUtils.split(menuPermissions, ","));
//        }
//        return perms;
//    }
//
//    private boolean isAdmin(Admin admin) {
//        if (Objects.equals(admin.getUsername(), "admin")) {
//            return true;
//        }
//
//        return false;
//    }
//
//    private List<AuthTreeUnit> buildAuthTree(List<InitData.MenuInfo> menuInfoList, List<String> perms) {
//        if (perms == null) {
//            perms = Collections.emptyList();
//        }
//        List<AuthTreeUnit> result = new ArrayList<>();
//        for (InitData.MenuInfo menuInfo : menuInfoList) {
//            result.add(buildMenuInfo(menuInfo, perms));
//        }
//
//        return result;
//    }
//
//    private AuthTreeUnit buildMenuInfo(InitData.MenuInfo menuInfo, List<String> perms) {
//        AuthTreeUnit treeUnit = new AuthTreeUnit();
//        treeUnit.setTitle(menuInfo.getTitle());
//        treeUnit.setId(menuInfo.getId());
//        treeUnit.setChecked(perms.contains(menuInfo.getId()));
//        for (InitData.MenuInfo info : menuInfo.getChild()) {
//            treeUnit.getChildren().add(buildMenuInfo(info, perms));
//        }
//
//        return treeUnit;
//    }
//
//}
