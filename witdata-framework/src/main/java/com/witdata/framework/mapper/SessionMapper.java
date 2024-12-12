package com.witdata.framework.mapper;

import com.witdata.common.domain.dto.SessionDto;
import com.witdata.common.domain.entity.TUserSession;
import com.witdata.common.domain.req.SessionRequest;
import com.witdata.framework.domain.res.SessionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SessionMapper {

    SessionMapper INSTANCE = Mappers.getMapper(SessionMapper.class);

    TUserSession toTUserSessionBySessionRequest(SessionRequest sessionRequest);

    TUserSession toTUserSessionBySessionDto(SessionDto sessionDto);

    SessionDto toSessionDto(TUserSession tUserSession);

    List<SessionDto> toSessionDtoList(List<TUserSession> tUserSessionList);

    List<SessionResponse> toSessionResponseList(List<TUserSession> tUserSessionList);

}
