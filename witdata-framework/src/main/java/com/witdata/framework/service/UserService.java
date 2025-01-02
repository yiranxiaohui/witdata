package com.witdata.framework.service;

import com.witdata.common.domain.dto.UserDto;
import com.witdata.common.domain.vo.UserVo;

import java.util.List;

public interface UserService {

    UserDto getUserDtoByUsername(String username);

    UserDto getUserInfoById(Long userId);

    UserVo getUserVoById(Long userId);

    List<UserVo> getUserList();

    List<UserVo> searchUserList(String searchRequst);

    void follow(Long followeeId);

    List<UserDto> getUserInfoList();

    void deleteUserByUserId(Long userId);

    void editUserPasswordByUserId(UserDto userDto);

    void editUserInfoByUserId(UserDto userDto);
}
