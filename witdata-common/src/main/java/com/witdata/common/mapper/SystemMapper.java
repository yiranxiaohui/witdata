package com.witdata.common.mapper;

import com.witdata.common.domain.dto.TagDto;
import com.witdata.common.domain.entity.TTag;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SystemMapper {

    SystemMapper INSTANCE = Mappers.getMapper(SystemMapper.class);

    TagDto toTagDto(TTag tTag);

    List<TagDto> toTagDtoList(List<TTag> tTagList);

    TTag toTTag(TagDto tagDto);
}
