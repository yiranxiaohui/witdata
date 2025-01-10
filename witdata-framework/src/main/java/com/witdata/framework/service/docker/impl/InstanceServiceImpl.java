package com.witdata.framework.service.docker.impl;

import com.witdata.common.base.service.InstanceBaseService;
import com.witdata.common.domain.entity.TInstance;
import com.witdata.common.util.IdUtils;
import com.witdata.framework.mapper.InstanceMapper;
import com.witdata.framework.service.docker.InstanceService;
import com.witdata.grpc.service.GrpcInstanceService;
import com.witdata.grpc.domain.GrpcSession;
import com.witdata.grpc.domain.InstanceDto;
import com.witdata.rabbit.domain.Handle;
import com.witdata.rabbit.producer.InstanceProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstanceServiceImpl implements InstanceService {
    private final InstanceBaseService instanceBaseService;
    private final InstanceProducer instanceProducer;

    @Override
    public List<InstanceDto> getInstanceList() {
        List<TInstance> tInstanceList = instanceBaseService.list();
        return InstanceMapper.INSTANCE.toInstanceDtoList(tInstanceList);
    }

    @Override
    @Transactional
    public InstanceDto registerInstance(InstanceDto instanceDto) {
        if (!ObjectUtils.isEmpty(instanceDto)) {
            TInstance tInstance = InstanceMapper.INSTANCE.toTInstance(instanceDto);
            tInstance.setId(IdUtils.createId());
            tInstance.setStatus(instanceDto.getStatus());
            instanceBaseService.save(tInstance);
            instanceProducer.send(tInstance.getId(), Handle.RegisterInstance, instanceDto);
        }
        return null;
    }
}
