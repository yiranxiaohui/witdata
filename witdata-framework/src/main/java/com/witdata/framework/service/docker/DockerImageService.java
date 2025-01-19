package com.witdata.framework.service.docker;

import com.witdata.common.domain.docker.Image;
import com.witdata.common.domain.docker.InstanceImage;

import java.util.List;

public interface DockerImageService {

    List<Image> getImageList(Long instanceId);

    void removeImage(InstanceImage instanceImage);

    void pullImage(InstanceImage instanceImage);
}
