package com.witdata.common.service.community;

import com.witdata.common.domain.dto.TagDto;

import java.util.List;

public interface CommunityTagService {
    List<TagDto> getCommunityTagList(Long communityId);

    void addDefaultTag(Long communityId);
}
