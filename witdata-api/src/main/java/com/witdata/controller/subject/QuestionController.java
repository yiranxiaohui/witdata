package com.witdata.controller.subject;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.QuestionDto;
import com.witdata.common.domain.dto.SubjectQuestionDto;
import com.witdata.common.service.subject.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/create")
    public Result<String> createQuestion(@RequestBody SubjectQuestionDto subjectQuestionDto) {
        questionService.createQuestion(subjectQuestionDto);
        return Result.ok(Status.CREATESUCCESS);
    }

    @DeleteMapping("/delete")
    public Result<String> deleteQuestion(@RequestParam("questionId") Long questionId) {
        questionService.deleteQuestionById(questionId);
        return Result.ok(Status.DELETESUCCESS);
    }

    @GetMapping("/latest")
    public Result<List<QuestionDto>> getLatestQuestion(@RequestParam("subjectId") Long subjectId) {
        List<QuestionDto> questionDtoList = questionService.getLatestQuestionListBySubjectId(subjectId);
        return Result.ok(Status.SUCCESS, questionDtoList);
    }

    @GetMapping("/info")
    public Result<QuestionDto> getQuestionInfo(@RequestParam("id") Long id) {
        QuestionDto questionInfo = questionService.getQuestionInfo(id);
        return Result.ok(Status.SUCCESS, questionInfo);
    }
}
