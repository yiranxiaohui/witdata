package com.witdata.framework.service;

import com.witdata.common.domain.dto.UserDto;

public interface UserService {

    UserDto getUserDtoByUsername(String username);

    UserDto getUserInfo();
}
