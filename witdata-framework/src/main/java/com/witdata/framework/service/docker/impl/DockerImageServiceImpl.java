package com.witdata.framework.service.docker.impl;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.util.IdUtils;
import com.witdata.framework.domain.docker.DockerImage;
import com.witdata.framework.service.docker.DockerImageService;
import com.witdata.grpc.docker.GrpcInstanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DockerImageServiceImpl implements DockerImageService {
    private final GrpcInstanceService grpcInstanceService;

    @Override
    public List<DockerImage> getImageList(Long instanceId) {
        String data = grpcInstanceService.send(instanceId, IdUtils.createId(), "/image/list", null);
        return JSON.parseArray(data, DockerImage.class);
    }
}
