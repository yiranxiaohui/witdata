package com.witdata.controller.online.code;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.framework.domain.dto.UserInstanceDto;
import com.witdata.framework.service.OnlineCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/online/code")
public class OnlineCodeController {
    private final OnlineCodeService onlineCodeService;

    @GetMapping("/list")
    public Result<List<UserInstanceDto>> getUserInstanceList(@RequestParam("userId") Long userId) {
        List<UserInstanceDto> userInstanceList = onlineCodeService.getUserInstanceList(userId);
        return Result.ok(Status.SUCCESS, userInstanceList);
    }

    @PostMapping("/create")
    public Result<String> createUserInstance(@RequestBody UserInstanceDto userInstanceDto) {
        onlineCodeService.createUserInstance(userInstanceDto);
        return Result.ok(Status.CREATESUCCESS);
    }

}
