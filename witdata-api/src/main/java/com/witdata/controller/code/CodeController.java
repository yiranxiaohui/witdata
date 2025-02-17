package com.witdata.controller.code;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.CodeDto;
import com.witdata.common.domain.entity.TUserEnvironment;
import com.witdata.common.service.sql.SqlService;
import com.witdata.framework.service.code.CodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/code")
@RequiredArgsConstructor
public class CodeController {
    private final CodeService codeService;

    @GetMapping("/list")
    public Result<List<CodeDto>> getUserCodeList(@RequestParam("userId") Long userId) {
        List<CodeDto> codeDtoList = codeService.getUserCodeList(userId);
        return Result.ok(Status.SUCCESS, codeDtoList);
    }

    @PostMapping("/create")
    public Result<String> createCodeEnvironment(@RequestBody CodeDto codeDto) {
        codeService.createCodeEnvironment(codeDto);
        return Result.ok(Status.CREATESUCCESS);
    }

    @PostMapping("/run")
    public Result<String> runCode(@RequestBody CodeDto codeDto) {
        codeService.runCode();
        return Result.ok();
    }
}
