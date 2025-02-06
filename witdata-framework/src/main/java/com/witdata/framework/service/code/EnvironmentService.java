package com.witdata.framework.service.code;

import com.witdata.common.domain.dto.EnvironmentDto;

import java.util.List;

public interface EnvironmentService {

    List<EnvironmentDto> getEnvironmentList();

    void createEnvironment(EnvironmentDto environmentDto);

    EnvironmentDto getEnvironmentById(Long id);
}
