package com.witdata.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.UserBaseService;
import com.witdata.common.domain.entity.TUser;
import com.witdata.common.domain.dto.UserDto;
import com.witdata.framework.mapper.UserMapper;
import com.witdata.framework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserBaseService userBaseService;

    @Override
    public UserDto getUserDtoByUsername(String username) {
        TUser tUser = userBaseService.getOne(new QueryWrapper().eq("username", username));
        System.out.println("tUser = " + tUser);
        return UserMapper.INSTANCE.toUserDTO(tUser);
    }
}
