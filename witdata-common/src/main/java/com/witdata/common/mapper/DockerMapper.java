package com.witdata.common.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DockerMapper {
    DockerMapper INSTANCE = Mappers.getMapper(DockerMapper.class);


}
