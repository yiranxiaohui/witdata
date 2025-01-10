package com.witdata.controller.docker;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.framework.domain.dto.docker.InstanceContainerDto;
import com.witdata.common.domain.docker.Container;
import com.witdata.framework.service.docker.DockerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docker/container")
@RequiredArgsConstructor
public class ContainerController {
    private final DockerService dockerService;

    @PostMapping("/create")
    public Result<Container> createContainer(@RequestBody InstanceContainerDto instanceContainerDto) {
        Container container = dockerService.createContainer(instanceContainerDto);
        System.out.println("container = " + container);
        return Result.ok(Status.CREATESUCCESS, container);
    }

    @PostMapping("/start")
    public Result<String> startContainer(@RequestBody InstanceContainerDto instanceContainerDto) {
        dockerService.startContainer(instanceContainerDto);
        return Result.ok(Status.STARTSUCCESS);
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
