package com.witdata.framework.service;

import com.witdata.framework.domain.dto.UserDto;

public interface UserService {

    UserDto getUserDtoByUsername(String username);

}
