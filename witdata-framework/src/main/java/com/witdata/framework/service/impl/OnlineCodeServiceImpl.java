package com.witdata.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.UserInstanceBaseService;
import com.witdata.common.domain.entity.TUserInstance;
import com.witdata.common.util.IdUtils;
import com.witdata.framework.domain.dto.UserInstanceDto;
import com.witdata.framework.mapper.UserMapper;
import com.witdata.framework.service.OnlineCodeService;
import com.witdata.framework.service.docker.DockerService;
import com.witdata.framework.service.docker.InstanceService;
import com.witdata.grpc.domain.Container;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OnlineCodeServiceImpl implements OnlineCodeService {
    private final UserInstanceBaseService userInstanceBaseService;
    private final InstanceService instanceService;
    private final DockerService dockerService;

    @Override
    public List<UserInstanceDto> getUserInstanceList(Long userId) {
        List<TUserInstance> tUserInstanceList = userInstanceBaseService.list(new QueryWrapper().eq("user_id", userId));
        return UserMapper.INSTANCE.toUserInstanceDtoList(tUserInstanceList);
    }

    @Override
    public void createUserInstance(UserInstanceDto userInstanceDto) {
        String name = UUID.randomUUID().toString().replace("-", "");
        Container container = dockerService.createContainer(userInstanceDto.getInstanceId(), userInstanceDto.getImageId(), name);
        TUserInstance tUserInstance = UserMapper.INSTANCE.toTUserInstance(userInstanceDto);
        tUserInstance.setContainerId(container.getId());
        tUserInstance.setId(IdUtils.createId());
        tUserInstance.setCreated(LocalDateTime.now());
        tUserInstance.setUpdated(LocalDateTime.now());
        tUserInstance.setDelFlag(false);
        userInstanceBaseService.save(tUserInstance);
    }
}
