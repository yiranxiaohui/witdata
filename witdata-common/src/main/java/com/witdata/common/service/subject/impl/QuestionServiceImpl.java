package com.witdata.common.service.subject.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.domain.dto.QuestionDto;
import com.witdata.common.mapper.SubjectMapper;
import com.witdata.common.service.subject.QuestionService;
import com.witdata.mysql.base.service.QuestionBaseService;
import com.witdata.mysql.base.service.SubjectQuestionBaseService;
import com.witdata.mysql.domain.entity.TQuestion;
import com.witdata.mysql.domain.entity.TSubjectQuestion;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionServiceImpl implements QuestionService {
    private final QuestionBaseService questionBaseService;
    private final SubjectQuestionBaseService subjectQuestionBaseService;

    @Override
    public List<QuestionDto> getQuestionListBySubjectId(Long subjectId) {
        QueryWrapper queryWrapper = new QueryWrapper().eq("subject_id", subjectId);
        List<TSubjectQuestion> tSubjectQuestionList = subjectQuestionBaseService.list(queryWrapper);
        if (CollectionUtils.isEmpty(tSubjectQuestionList)) return List.of();
        List<Long> idList = tSubjectQuestionList.stream().map(TSubjectQuestion::getQuestionId).toList();
        List<TQuestion> tQuestionList = questionBaseService.listByIds(idList);
        if (CollectionUtils.isEmpty(tQuestionList)) return List.of();
        return SubjectMapper.INSTANCE.toQuestionDtoList(tQuestionList);
    }
}
