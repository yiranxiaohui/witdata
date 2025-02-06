package com.witdata.controller.code;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.EnvironmentDto;
import com.witdata.framework.service.code.EnvironmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/code/environment")
public class EnvironmentController {
    private final EnvironmentService environmentService;

    @GetMapping("/list")
    public Result<List<EnvironmentDto>> getEnvironmentList() {
        List<EnvironmentDto> environmentList = environmentService.getEnvironmentList();
        return Result.ok(Status.SUCCESS, environmentList);
    }

    @PostMapping("/create")
    public Result<String> createEnvironment(@RequestBody EnvironmentDto environmentDto) {
        environmentService.createEnvironment(environmentDto);
        return Result.ok(Status.CREATESUCCESS);
    }

}
