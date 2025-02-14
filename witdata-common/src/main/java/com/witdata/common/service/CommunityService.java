package com.witdata.common.service;

import com.witdata.common.domain.dto.CommunityDto;

import java.util.List;

public interface CommunityService {

    List<CommunityDto> getCommunityList();

    List<CommunityDto> getCommunityListByUserId(Long userId);
}
