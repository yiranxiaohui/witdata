package com.witdata.common.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.CommunityBaseService;
import com.witdata.common.domain.dto.CommunityDto;
import com.witdata.common.domain.entity.TCommunity;
import com.witdata.common.mapper.CommunityMapper;
import com.witdata.common.service.CommunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommunityServiceImpl implements CommunityService {
    private final CommunityBaseService communityBaseService;

    @Override
    public List<CommunityDto> getCommunityList() {
        List<TCommunity> tCommunityList = communityBaseService.list();
        return CommunityMapper.INSTANCE.toCommunityDtoList(tCommunityList);
    }

    @Override
    public List<CommunityDto> getCommunityListByUserId(Long userId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("creator", userId);
        List<TCommunity> tCommunityList = communityBaseService.list(queryWrapper);
        return CommunityMapper.INSTANCE.toCommunityDtoList(tCommunityList);
    }
}
