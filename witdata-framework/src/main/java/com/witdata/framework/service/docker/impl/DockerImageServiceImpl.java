package com.witdata.framework.service.docker.impl;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.domain.docker.Image;
import com.witdata.common.domain.docker.InstanceImage;
import com.witdata.framework.service.docker.DockerImageService;
import com.witdata.rabbit.domain.Handle;
import com.witdata.rabbit.producer.InstanceProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DockerImageServiceImpl implements DockerImageService {
    private final InstanceProducer instanceProducer;

    @Override
    public List<Image> getImageList(Long instanceId) {
        String data = instanceProducer.send(instanceId, Handle.GetImageList, null);
        return JSON.parseArray(data, Image.class);
    }

    @Override
    public void removeImage(InstanceImage instanceImage) {
        Image image = Image.builder()
                .id(instanceImage.getImageId())
                .build();
        instanceProducer.send(instanceImage.getInstanceId(), Handle.RemoveImage, image);
    }
}
