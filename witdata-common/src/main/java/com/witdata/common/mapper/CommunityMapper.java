package com.witdata.common.mapper;

import com.witdata.common.domain.dto.CommunityDto;
import com.witdata.common.domain.entity.TCommunity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CommunityMapper {

    CommunityMapper INSTANCE = Mappers.getMapper(CommunityMapper.class);

    CommunityDto toCommunityDto(TCommunity community);

    List<CommunityDto> toCommunityDtoList(List<TCommunity> communityList);

    TCommunity toTCommunity(CommunityDto communityDto);

    List<TCommunity> toTCommunityList(List<CommunityDto> communityDtoList);
}
