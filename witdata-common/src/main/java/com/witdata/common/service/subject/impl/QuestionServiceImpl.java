package com.witdata.common.service.subject.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.QuestionDto;
import com.witdata.common.domain.dto.SubjectQuestionDto;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.mapper.SubjectMapper;
import com.witdata.common.service.subject.QuestionService;
import com.witdata.common.util.IdUtils;
import com.witdata.mysql.base.service.QuestionBaseService;
import com.witdata.mysql.base.service.SubjectQuestionBaseService;
import com.witdata.mysql.domain.entity.TQuestion;
import com.witdata.mysql.domain.entity.TSubjectQuestion;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Comparator;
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

    @Override
    @Transactional
    public void createQuestion(SubjectQuestionDto subjectQuestionDto) {
        Long questionId = IdUtils.createId();
        boolean save = subjectQuestionBaseService.save(TSubjectQuestion.builder()
                .id(IdUtils.createId())
                .subjectId(subjectQuestionDto.getSubjectId())
                .questionId(questionId)
                .joined(LocalDateTime.now())
                .build());
        TQuestion tQuestion = SubjectMapper.INSTANCE.toTQuestion(subjectQuestionDto.getQuestion());
        tQuestion.setId(questionId);
        tQuestion.setCreated(LocalDateTime.now());
        tQuestion.setUpdated(LocalDateTime.now());
        boolean save1 = questionBaseService.save(tQuestion);
        if (!save || !save1) {
            throw new GlobalException(Status.CREATEERROR);
        }
    }

    @Override
    @Transactional
    public void deleteQuestionById(Long questionId) {
        boolean removed = subjectQuestionBaseService.remove(new QueryWrapper().eq("question_id", questionId));
        boolean removed1 = questionBaseService.removeById(questionId);
        if (!removed || !removed1) throw new GlobalException(Status.DELETEERROR);
    }

    @Override
    public List<QuestionDto> getLatestQuestionListBySubjectId(Long subjectId) {
        List<QuestionDto> questionDtoList = getQuestionListBySubjectId(subjectId);
        questionDtoList.sort(Comparator.comparing(QuestionDto::getUpdated));
        return questionDtoList;
    }

    @Override
    public QuestionDto getQuestionInfo(Long id) {
        TQuestion tQuestion = questionBaseService.getById(id);
        return SubjectMapper.INSTANCE.toQuestionDto(tQuestion);
    }
}
