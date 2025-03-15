package com.witdata.common.service.subject;

import com.witdata.common.domain.dto.QuestionDto;

import java.util.List;

public interface QuestionService {
    List<QuestionDto> getQuestionListBySubjectId(Long subjectId);
}
