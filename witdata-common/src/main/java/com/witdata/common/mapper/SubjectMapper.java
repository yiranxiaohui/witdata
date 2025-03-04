package com.witdata.common.mapper;

import com.witdata.common.domain.dto.SubjectSetDto;
import com.witdata.common.domain.entity.TSubjectSet;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectMapper {
    SubjectMapper INSTANCE = Mappers.getMapper(SubjectMapper.class);

    List<TSubjectSet> toTSubjectSetList(List<SubjectSetDto> subjectDtoList);

    List<SubjectSetDto> toSubjectSetDtoList(List<TSubjectSet> tSubjectSetList);

    SubjectSetDto toSubjectSetDto(TSubjectSet tSubjectSet);

    TSubjectSet toTSubjectSet(SubjectSetDto subjectDto);

}
