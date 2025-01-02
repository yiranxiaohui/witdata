package com.witdata.controller.code;

import com.witdata.common.domain.Result;
import com.witdata.framework.service.sql.SqlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/code")
@RequiredArgsConstructor
public class CodeController {
    private final SqlService sqlService;

    public Result<String> execSql() {

        return Result.ok();
    }

}
