package com.witdata.common.service.subject;

import com.witdata.common.domain.dto.SubjectSetDto;

import java.util.List;

public interface SubjectSetService {
    List<SubjectSetDto> getSubjectSetList();

    void addSubjectSet(SubjectSetDto subjectDto);
}
