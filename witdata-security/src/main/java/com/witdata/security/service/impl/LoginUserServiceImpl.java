package com.witdata.security.service.impl;

import com.witdata.common.domain.Status;
import com.witdata.common.exception.GlobalException;
import com.witdata.framework.domain.dto.UserDto;
import com.witdata.framework.service.PermService;
import com.witdata.framework.service.RoleService;
import com.witdata.framework.service.UserService;
import com.witdata.security.domain.LoginUser;
import com.witdata.security.service.LoginUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Set;

@Service
@Slf4j
@RequiredArgsConstructor
public class LoginUserServiceImpl implements LoginUserService {
    private final UserService userService;
    private final PermService permService;
    private final RoleService roleService;

    @Override
    public LoginUser getLoginUserByUsername(String username) {
        UserDto userDto = userService.getUserDtoByUsername(username);
        if (ObjectUtils.isEmpty(userDto)) throw new GlobalException(Status.USERNOTFOUND);
        Long userId = userDto.getId();
        Set<String> permList = permService.getPermCodeSetByUserId(userId);
        Set<String> roleList = roleService.getRoleCodeSetByUserId(userId);
        return new LoginUser(userId, permList, roleList, userDto);
    }
}
