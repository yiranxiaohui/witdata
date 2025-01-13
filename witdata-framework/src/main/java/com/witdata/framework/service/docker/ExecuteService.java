package com.witdata.framework.service.docker;

import com.witdata.common.domain.dto.ExecuteDto;
import com.witdata.common.domain.dto.InstanceContainerDto;

public interface ExecuteService {
    String createExecute(InstanceContainerDto instanceContainerDto);

    void startExecute(ExecuteDto instanceContainerDto);

    void sendCommand(ExecuteDto instanceContainerDto);
}
