package com.witdata.framework.mapper;

import com.witdata.common.domain.dto.UserContainerDto;
import com.witdata.common.domain.entity.TUserDocker;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DockerMapper {

    DockerMapper INSTANCE = Mappers.getMapper(DockerMapper.class);

    UserContainerDto toUserContainerDto(TUserDocker tUserDocker);

    List<UserContainerDto> toUserContainerDtoList(List<TUserDocker> tUserDocker);


}
