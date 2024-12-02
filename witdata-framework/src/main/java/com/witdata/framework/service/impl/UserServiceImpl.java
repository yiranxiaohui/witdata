package com.witdata.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.UserBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.entity.TUser;
import com.witdata.common.domain.dto.UserDto;
import com.witdata.common.exception.GlobalException;
import com.witdata.framework.mapper.UserMapper;
import com.witdata.framework.service.UserService;
import com.witdata.framework.utils.IdUtls;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserBaseService userBaseService;
    private final IdUtls idUtls;

    @Override
    public UserDto getUserDtoByUsername(String username) {
        TUser tUser = userBaseService.getOne(new QueryWrapper().eq("username", username));
        return UserMapper.INSTANCE.toUserDTO(tUser);
    }

    @Override
    public UserDto getUserInfo() {
        Long userId = idUtls.getIdByRequest();
        if (ObjectUtils.isEmpty(userId)) throw new GlobalException(Status.USERNOTFOUND);
        TUser tUser = userBaseService.getById(userId);
        return UserMapper.INSTANCE.toUserDTO(tUser);
    }
}
