package com.witdata.framework.service.docker;

import com.witdata.framework.domain.dto.docker.ExecuteDto;
import com.witdata.framework.domain.dto.docker.InstanceContainerDto;

public interface ExecuteService {
    String createExecute(InstanceContainerDto instanceContainerDto);

    void startExecute(ExecuteDto instanceContainerDto);

    void sendCommand(ExecuteDto instanceContainerDto);
}
