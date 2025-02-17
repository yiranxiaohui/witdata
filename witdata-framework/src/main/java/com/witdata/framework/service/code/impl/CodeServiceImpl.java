package com.witdata.framework.service.code.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.UserEnvironmentBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.docker.Container;
import com.witdata.common.domain.dto.CodeDto;
import com.witdata.common.domain.dto.EnvironmentDto;
import com.witdata.common.domain.dto.InstanceDto;
import com.witdata.common.domain.entity.TUserEnvironment;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.mapper.EnvironmentMapper;
import com.witdata.common.util.IdUtils;
import com.witdata.framework.service.code.CodeService;
import com.witdata.framework.service.code.EnvironmentService;
import com.witdata.framework.service.docker.ContainerService;
import com.witdata.rabbit.service.InstanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CodeServiceImpl implements CodeService {
    private final UserEnvironmentBaseService userEnvironmentBaseService;
    private final EnvironmentService environmentService;
    private final InstanceService instanceService;
    private final ContainerService containerService;

    @Override
    public void createCodeEnvironment(CodeDto codeDto) {
        InstanceDto instance = codeDto.getInstance();
        if (ObjectUtils.isEmpty(instance)) throw new GlobalException(Status.INSTANCEISNOTEXISTS);
        EnvironmentDto environment = codeDto.getEnvironment();
        if (ObjectUtils.isEmpty(environment)) throw new GlobalException(Status.ENVIRONMENTNOTEXISTS);
        Container container = containerService.createContainer(instance.getId(), environment.getImageName());
        System.out.println("container = " + container);
        TUserEnvironment tUserEnvironment = TUserEnvironment.builder()
                .id(IdUtils.createId())
                .name(codeDto.getName())
                .userId(codeDto.getUser().getId())
                .instanceId(instance.getId())
                .environmentId(environment.getId())
                .containerId(container.getId())
                .build();
        userEnvironmentBaseService.save(tUserEnvironment);
    }

    @Override
    public List<CodeDto> getUserCodeList(Long userId) {
        List<TUserEnvironment> tUserEnvironmentList =
                userEnvironmentBaseService.list(
                        new QueryWrapper().eq("user_id", userId)
                );
        List<CodeDto> codeDtoList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(tUserEnvironmentList)) {
            tUserEnvironmentList.forEach(tUserEnvironment -> {
                EnvironmentDto environmentDto = environmentService.getEnvironmentById(tUserEnvironment.getEnvironmentId());
                InstanceDto instanceDto = instanceService.getInstanceById(tUserEnvironment.getInstanceId());
                if (ObjectUtils.isEmpty(instanceDto)) return;
                Container containerStatus = containerService.getContainerStatus(instanceDto.getId(), tUserEnvironment.getContainerId());
                codeDtoList.add(CodeDto.builder()
                                .id(tUserEnvironment.getId())
                                .containerId(containerStatus.getId())
                                .name(tUserEnvironment.getName())
                                .environment(environmentDto)
                                .instance(instanceDto)
                                .status(containerStatus.getStatus())
                        .build());
            });
        }
        return codeDtoList;
    }

    @Override
    public void runCode() {

    }

    @Override
    public EnvironmentDto getEnvironmentByCodeId(Long codeId) {
        TUserEnvironment tUserEnvironment = userEnvironmentBaseService.getById(codeId);
        return environmentService.getEnvironmentById(tUserEnvironment.getEnvironmentId());
    }
}
