package com.witdata.rabbit.service;


import com.witdata.common.domain.dto.InstanceDto;

import java.util.List;

public interface InstanceService {
    List<InstanceDto> getInstanceList();

    InstanceDto registerInstance(InstanceDto instanceDto);

    void updateInstance(InstanceDto instanceDto);

    InstanceDto getInstanceById(Long instanceId);

    void deleteInstance(Long id);
}
