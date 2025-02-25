package com.witdata.common.service.system;

import com.witdata.common.domain.dto.TagDto;

import java.util.List;

public interface TagService {
    List<TagDto> getTagList();

    void addTag(TagDto tagDto);

    List<TagDto> getTagListByType(String type);
}
