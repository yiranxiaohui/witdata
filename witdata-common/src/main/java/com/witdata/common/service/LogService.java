package com.witdata.common.service;

import com.witdata.common.domain.dto.LogDto;
import com.witdata.common.domain.vo.VisitTimesVo;

import java.util.List;

public interface LogService {

    void createLog(LogDto logDto);

    List<LogDto> getLogDtoList();

    VisitTimesVo getVisitTimestamp();

    Long getVisitCount();
}
