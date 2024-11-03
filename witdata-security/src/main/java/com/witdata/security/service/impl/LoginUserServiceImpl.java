package com.witdata.security.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.security.domain.LoginUser;
import com.witdata.security.service.LoginUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * DATETIME: 2024/2/7 21:25
 * USER: admin
 **/
@Service
@Slf4j
@RequiredArgsConstructor
public class LoginUserServiceImpl implements LoginUserService {
    @Override
    public LoginUser getLoginUserByUsername(String username) {
        return null;
    }

//    private final UserBaseService userbaseService;
//    private final PermService permService;
//    private final RoleService roleService;
//
//    @Override
//    @Transactional
//    public LoginUser getLoginUserByUsername(String username) {
//        TUser user = userbaseService.getOne(new QueryWrapper().eq("username", username));
//        if(ObjectUtils.isEmpty(user)) throw new GlobalException(Status.USERNOTFOUND);
//        Set<String> permSet = new HashSet<>();
//        Set<String> permTmp1 = permService.getUserPermSetByUserId(user.getId());
//        if(!CollectionUtils.isEmpty(permTmp1)) permSet.addAll(permTmp1);
//        List<Long> roleIdList = roleService.getRoleIdByUserId(user.getId());
//        Set<String> roleSet = roleService.getRoleSetByRoleId(roleIdList);
//        Set<String> permTmp2 = permService.getUserPermSetByRoleIdList(roleIdList);
//        if(!CollectionUtils.isEmpty(permTmp2)) permSet.addAll(permTmp2);
//        return new LoginUser(user.getId(), permSet, roleSet, user);
//    }
}
