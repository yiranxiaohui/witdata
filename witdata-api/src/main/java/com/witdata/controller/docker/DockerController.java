package com.witdata.controller.docker;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.UserContainerDto;
import com.witdata.framework.service.docker.DockerService;
import com.witdata.framework.utils.IdUtls;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docker")
@RequiredArgsConstructor
public class DockerController {
    private final IdUtls idUtls;
    private final DockerService dockerService;

    @GetMapping("/container/list")
    public Result<List<UserContainerDto>> getDockerList() {
        Long id = idUtls.createId();
        List<UserContainerDto> userDockerDtoList = dockerService.getContainerList(id);
        return Result.ok(Status.SUCCESS, userDockerDtoList);
    }

    @PostMapping("/container/start")
    public Result<String> startContainer(@RequestParam("containerId") Long containerId) {
        Long id = idUtls.createId();
        dockerService.startContainer(id, containerId);
        return Result.ok();
    }

    @DeleteMapping("/container/remove")
    public Result<String> removeContainer(@RequestParam("containerId") Long containerId) {
        Long id = idUtls.createId();
        dockerService.removeContainer(id, containerId);
        return Result.ok(Status.DELETESUCCESS);
    }

    @PostMapping("/container/stop")
    public Result<String> stopContainer(@RequestParam("containerId") Long containerId) {
        Long id = idUtls.createId();
        dockerService.stopContainer(id, containerId);
        return Result.ok(Status.STOPDOCKER);
    }

}
