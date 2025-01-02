package com.witdata.framework.service.docker.impl;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.base.service.UserDockerBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.UserContainerDto;
import com.witdata.common.domain.entity.TUserDocker;
import com.witdata.common.exception.GlobalException;
import com.witdata.framework.domain.dto.docker.CreateContainer;
import com.witdata.framework.domain.dto.docker.Execute;
import com.witdata.framework.domain.dto.docker.StartContainer;
import com.witdata.framework.mapper.DockerMapper;
import com.witdata.framework.service.docker.DockerService;
import com.witdata.framework.utils.IdUtls;
import com.witdata.grpc.gen.docker.DockerImpl;
import com.witdata.grpc.gen.docker.ExecReply;
import com.witdata.grpc.gen.docker.ExecRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class DockerServiceImpl implements DockerService {
    private final IdUtls idUtls;
    private final UserDockerBaseService userDockerBaseService;

    public void createContainer(Long id, String image, String name) {
        CreateContainer createContainer = CreateContainer.builder()
                .image(image)
                .name(name)
                .build();
        ExecReply build = ExecReply.newBuilder()
                .setId(id)
                .setType("/container/create")
                .setStatus(JSON.toJSONString(createContainer))
                .build();
        ExecRequest recv = DockerImpl.waitRecv(build);
        if (ObjectUtils.isEmpty(recv)) throw new GlobalException(Status.CREATECONTAINERERROR);
        log.info("create container: {}", recv);
        Long userId = idUtls.getUserIdByRequest();
        boolean save = userDockerBaseService.save(TUserDocker.builder()
                .id(id)
                .name(name)
                .userId(userId)
                .status(0)
                .delFlag(false)
                .created(LocalDateTime.now())
                .updated(LocalDateTime.now())
                .build());
        if (!save) throw new GlobalException(Status.SAVECONTAINERERROR);
    }

    @Override
    public void startContainer(Long id, Long containerId) {
        if (ObjectUtils.isEmpty(containerId)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        TUserDocker tUserDocker = userDockerBaseService.getById(containerId);
        if (ObjectUtils.isEmpty(tUserDocker)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        StartContainer startContainer = StartContainer.builder()
                .name(tUserDocker.getName())
                .build();
        ExecReply reply = ExecReply.newBuilder()
                .setId(id)
                .setType("/container/start")
                .setStatus(JSON.toJSONString(startContainer))
                .build();
        ExecRequest recv = DockerImpl.waitRecv(reply);
        if (ObjectUtils.isEmpty(recv)) throw new GlobalException(Status.CREATECONTAINERERROR);
    }

    @Override
    public List<UserContainerDto> getContainerList(Long id) {
        List<TUserDocker> tUserDockerList = userDockerBaseService.list();
        return DockerMapper.INSTANCE.toUserContainerDtoList(tUserDockerList);
    }

    @Override
    @Transactional
    public void removeContainer(Long id, Long containerId) {
        if (ObjectUtils.isEmpty(containerId)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        TUserDocker tUserDocker = userDockerBaseService.getById(containerId);
        if (ObjectUtils.isEmpty(tUserDocker)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        StartContainer startContainer = StartContainer.builder()
                .name(tUserDocker.getName())
                .build();
        ExecReply reply = ExecReply.newBuilder()
                .setId(id)
                .setType("/container/remove")
                .setStatus(JSON.toJSONString(startContainer))
                .build();
        ExecRequest recv = DockerImpl.waitRecv(reply);
        userDockerBaseService.removeById(tUserDocker.getId());
        if (ObjectUtils.isEmpty(recv)) throw new GlobalException(Status.CREATECONTAINERERROR);
    }

    @Override
    public void stopContainer(Long id, Long containerId) {
        if (ObjectUtils.isEmpty(containerId)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        TUserDocker tUserDocker = userDockerBaseService.getById(containerId);
        if (ObjectUtils.isEmpty(tUserDocker)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        StartContainer startContainer = StartContainer.builder()
                .name(tUserDocker.getName())
                .build();
        ExecReply reply = ExecReply.newBuilder()
                .setId(id)
                .setType("/container/stop")
                .setStatus(JSON.toJSONString(startContainer))
                .build();
        ExecRequest recv = DockerImpl.waitRecv(reply);
        log.info("stop container: {}", recv);
        if (ObjectUtils.isEmpty(recv)) throw new GlobalException(Status.CREATECONTAINERERROR);
    }

    @Override
    public void create_execute(Long id, String containerName) {
        if (ObjectUtils.isEmpty(containerName)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        Execute execute = Execute.builder()
                .name(containerName)
                .build();
        ExecReply execReply = ExecReply.newBuilder()
                .setId(id)
                .setType("/execute/create")
                .setStatus(JSON.toJSONString(execute))
                .build();
        ExecRequest recv = DockerImpl.waitRecv(execReply);
        if (ObjectUtils.isEmpty(recv)) throw new GlobalException(Status.CREATECONTAINERERROR);
        log.info("create Execute: {}", recv);
    }

    @Override
    public void start_execute(Long id, String containerName, String command) {
        if (ObjectUtils.isEmpty(containerName) && ObjectUtils.isEmpty(command)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        Execute execute = Execute.builder()
                .name(containerName)
                .command(command)
                .build();
        ExecReply execReply = ExecReply.newBuilder()
                .setId(id)
                .setType("/execute/start")
                .setStatus(JSON.toJSONString(execute))
                .build();
        ExecRequest recv = DockerImpl.waitRecv(execReply);
        if (ObjectUtils.isEmpty(recv)) throw new GlobalException(Status.CREATECONTAINERERROR);
        log.info("start Execute: {}", recv);
    }
}
