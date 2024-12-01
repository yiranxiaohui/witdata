package com.witdata.framework.mapper;

import com.witdata.common.domain.dto.UserRoleDto;
import com.witdata.common.domain.entity.TUser;
import com.witdata.common.domain.entity.TUserRole;
import com.witdata.common.domain.req.RegisterRequest;
import com.witdata.common.domain.dto.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDto toUserDTO(TUser tUser);

    TUser toTUser(RegisterRequest registerRequest);

    TUserRole toTUserRole(UserRoleDto userRoleDto);

}
