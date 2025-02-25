package com.witdata.common.service.system;

import com.witdata.common.domain.dto.TagDto;

import java.util.List;

public interface TagService {
    List<TagDto> getTagList();

    List<TagDto> getTagListByIdList(List<Long> idList);

    void addTag(TagDto tagDto);

    List<TagDto> getTagListByType(String type);

    TagDto getTagById(Long id);
}
