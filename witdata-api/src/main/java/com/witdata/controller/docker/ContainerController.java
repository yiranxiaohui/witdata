package com.witdata.controller.docker;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.util.IdUtils;
import com.witdata.framework.domain.dto.docker.InstanceContainerDto;
import com.witdata.grpc.domain.Container;
import com.witdata.framework.service.docker.DockerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docker/container")
@RequiredArgsConstructor
public class ContainerController {
    private final DockerService dockerService;

    @PostMapping("/start")
    public Result<String> startContainer(@RequestBody InstanceContainerDto instanceContainerDto) {
        dockerService.startContainer(instanceContainerDto);
        return Result.ok(Status.DOCKERCONTAINERIDERROR);
    }

    @PostMapping("/remove")
    public Result<String> removeContainer(@RequestBody InstanceContainerDto instanceContainerDto) {
        dockerService.removeContainer(instanceContainerDto);
        return Result.ok(Status.DELETESUCCESS);
    }

    @PostMapping("/stop")
    public Result<String> stopContainer(@RequestBody InstanceContainerDto instanceContainerDto) {
        dockerService.stopContainer(instanceContainerDto);
        return Result.ok(Status.STOPDOCKERSUCCESS);
    }

    @GetMapping("/list")
    public Result<List<Container>> getContainerList(@RequestParam("instanceId") Long instanceId) {
        List<Container> containerList = dockerService.getContainerList(instanceId);
        return Result.ok(Status.SUCCESS, containerList);
    }

}
