package com.witdata.controller.community;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.service.community.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/community/member")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/state")
    public Result<Long> getState(@RequestParam("id") Long id) {
        long state = memberService.getState(id);
        return Result.ok(Status.SUCCESS, state);
    }

    @GetMapping("/check")
    public Result<Boolean> checkWhetherToJoin(@RequestParam("id") Long id) {
        boolean checked = memberService.checkWhetherToJoin(id);
        return Result.ok(Status.SUCCESS, checked);
    }

}
