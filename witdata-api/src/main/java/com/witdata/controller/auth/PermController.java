package com.witdata.controller.auth;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.PermDto;
import com.witdata.framework.service.PermService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth/perm")
public class PermController {

    private final PermService permService;

    @PostMapping("/add")
    public Result<String> addPerm(@RequestBody PermDto perm) {
        permService.savePerm(perm);
        return Result.ok(Status.REGISTERSUCCESS);
    }

    @GetMapping("/list")
    public Result<List<PermDto>> getPermList() {
        List<PermDto> permList = permService.getPermList();
        return Result.ok(Status.SUCCESS, permList);
    }


}
