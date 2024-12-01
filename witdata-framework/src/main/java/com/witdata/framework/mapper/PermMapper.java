package com.witdata.framework.mapper;

import com.witdata.common.domain.dto.PermDto;
import com.witdata.common.domain.entity.TPerm;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PermMapper {

    PermMapper INSTANCE = Mappers.getMapper(PermMapper.class);

    PermDto toPermDto(TPerm tPerm);

    TPerm toTPerm(PermDto permDto);

}
