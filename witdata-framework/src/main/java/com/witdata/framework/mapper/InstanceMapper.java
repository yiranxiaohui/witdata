package com.witdata.framework.mapper;

import com.witdata.common.domain.entity.TInstance;
import com.witdata.grpc.domain.InstanceDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface InstanceMapper {

    InstanceMapper INSTANCE = Mappers.getMapper(InstanceMapper.class);

    TInstance toTInstance(InstanceDto instanceDto);

    InstanceDto toInstanceDto(TInstance tInstance);

    List<InstanceDto> toInstanceDtoList(List<TInstance> tInstanceList);
}
