package com.witdata.common.service;

import com.witdata.common.domain.dto.UserInstanceDto;

import java.util.List;

public interface OnlineCodeService {
    List<UserInstanceDto> getUserInstanceList(Long userId);

    void createUserInstance(UserInstanceDto userInstanceDto);

//    void createUserInstance(UserInstanceDto userInstanceDto);
}
