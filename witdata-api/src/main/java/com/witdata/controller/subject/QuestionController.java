package com.witdata.controller.subject;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.QuestionDto;
import com.witdata.common.service.subject.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/question")
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;

    @GetMapping("/list")
    public Result<List<QuestionDto>> getQuestionList(@RequestParam("subjectId") Long subjectId) {
        List<QuestionDto> questionDtoList = questionService.getQuestionListBySubjectId(subjectId);
        return Result.ok(Status.SUCCESS, questionDtoList);
    }
}
