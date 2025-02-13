package com.witdata.controller.community;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.dto.CommunityDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/community")
public class CommunityController {

    @GetMapping("/list")
    public Result<String> getCommunityList() {

        return Result.ok();
    }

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


}
