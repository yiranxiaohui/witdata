package com.witdata.controller.docker;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.UserContainerDto;
import com.witdata.framework.service.docker.DockerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docker")
@RequiredArgsConstructor
public class DockerController {

    private final DockerService dockerService;

    @GetMapping("/container/list")
    public Result<List<UserContainerDto>> getDockerList() {
        List<UserContainerDto> userDockerDtoList = dockerService.getContainerList();
        return Result.ok(Status.SUCCESS, userDockerDtoList);
    }

    @PostMapping("/container/start")
    public Result<String> startContainer(@RequestParam("containerId") Long containerId) {
        dockerService.startContainer(containerId);
        return Result.ok();
    }

    @DeleteMapping("/container/remove")
    public Result<String> removeContainer(@RequestParam("containerId") Long containerId) {
        dockerService.removeContainer(containerId);
        return Result.ok();
    }

    @PostMapping("/container/stop")
    public Result<String> stopContainer(@RequestParam("containerId") Long containerId) {
        dockerService.stopContainer(containerId);
        return Result.ok();
    }

}
