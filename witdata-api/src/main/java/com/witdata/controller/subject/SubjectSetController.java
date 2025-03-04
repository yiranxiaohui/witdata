package com.witdata.controller.subject;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.SubjectSetDto;
import com.witdata.common.service.subject.SubjectSetService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/subject/set")
public class SubjectSetController {
    private final SubjectSetService subjectSetService;

    @GetMapping("/list")
    public Result<List<SubjectSetDto>> getSubjectSetList() {
        List<SubjectSetDto> subjectSetList = subjectSetService.getSubjectSetList();
        return Result.ok(Status.SUCCESS, subjectSetList);
    }

    @PostMapping("/add")
    public Result<String> addSubjectSet(@RequestBody SubjectSetDto subjectDto) {
        subjectSetService.addSubjectSet(subjectDto);
        return Result.ok(Status.AddSuccess);
    }
}
