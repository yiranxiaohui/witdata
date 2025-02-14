package com.witdata.controller.community;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.CommunityDto;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.service.CommunityService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/community")
@RequiredArgsConstructor
public class CommunityController {
    private final CommunityService communityService;
    private final IdUtils idUtils;

    @PostMapping("/create")
    public Result<String> createCommunity() {

        return Result.ok();
    }

    @PostMapping("/delete/{communityId}")
    public Result<String> deleteCommunity(@PathVariable Long communityId) {

        return Result.ok();
    }

    @PostMapping("/update")
    public Result<String> updateCommunity(@RequestBody CommunityDto communityDto) {
        return Result.ok();
    }

    @GetMapping("/list")
    public Result<List<CommunityDto>> getCommunityList() {
        List<CommunityDto> communityDtoList = communityService.getCommunityList();
        return Result.ok(Status.SUCCESS, communityDtoList);
    }

    @GetMapping("/user/list")
    public Result<List<CommunityDto>> getUserCommunityList() {
        Long userId = idUtils.getUserIdByRequest();
        if (ObjectUtils.isEmpty(userId)) throw new GlobalException(Status.GetUserIdError);
        List<CommunityDto> communityDtoList = communityService.getCommunityListByUserId(userId);
        return Result.ok(Status.SUCCESS, communityDtoList);
    }


}
