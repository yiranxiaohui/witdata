package com.witdata.framework.service.docker.impl;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.domain.Status;
import com.witdata.common.exception.GlobalException;
import com.witdata.framework.domain.dto.CreateContainer;
import com.witdata.framework.service.docker.DockerService;
import com.witdata.framework.utils.IdUtls;
import com.witdata.grpc.gen.docker.DockerImpl;
import com.witdata.grpc.gen.docker.ExecReply;
import com.witdata.grpc.gen.docker.ExecRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
@Slf4j
@RequiredArgsConstructor
public class DockerServiceImpl implements DockerService {
    private final IdUtls idUtls;

    public void createContainer(String image, String name) {
        Long id = idUtls.createId();
        CreateContainer createContainer = CreateContainer.builder()
                .image(image)
                .name(name)
                .build();
        ExecReply build = ExecReply.newBuilder()
                .setId(id)
                .setType("create")
                .setStatus(JSON.toJSONString(createContainer))
                .build();
        ExecRequest recv = DockerImpl.waitRecv(build);
        if (ObjectUtils.isEmpty(recv)) throw new GlobalException(Status.CREATECONTAINERERROR);

    }

}
