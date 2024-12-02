package com.witdata.controller.user;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.UserDto;
import com.witdata.framework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/user")
@RestController
public class UserController {

    private final UserService userService;

    @GetMapping("/info")
    public Result<UserDto> getUserInfo() {
        UserDto userDto = userService.getUserInfo();
        return Result.ok(Status.SUCCESS, userDto);
    }

}
