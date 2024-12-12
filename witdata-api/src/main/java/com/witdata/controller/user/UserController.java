package com.witdata.controller.user;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.UserDto;
import com.witdata.common.domain.vo.UserVo;
import com.witdata.framework.service.UserService;
import com.witdata.framework.utils.IdUtls;
import lombok.RequiredArgsConstructor;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/user")
@RestController
public class UserController {

    private final UserService userService;
    private final IdUtls idUtls;

    @GetMapping("/info")
    public Result<UserDto> getUserInfo(@RequestParam(value = "userId", required = false) Long userId) {
        if(ObjectUtils.isEmpty(userId)) userId = idUtls.getUserIdByRequest();
        UserDto userDto = userService.getUserInfoById(userId);
        return Result.ok(Status.SUCCESS, userDto);
    }

    @GetMapping("/list")
    public Result<List<UserVo>> getUserList() {
        List<UserVo> userList = userService.getUserList();
        return Result.ok(Status.SUCCESS, userList);
    }

    @GetMapping("/list/search")
    public Result<List<UserVo>> searchUserList(@RequestParam("keyword") String keyword) {
        List<UserVo> userList = userService.searchUserList(keyword);
        return Result.ok(Status.SUCCESS, userList);
    }

}
