package com.witdata.common.mapper;

import com.witdata.common.domain.dto.SessionDto;
import com.witdata.common.domain.entity.TSession;
import com.witdata.common.domain.entity.TUserSession;
import com.witdata.common.domain.req.SessionRequest;
import com.witdata.common.domain.res.SessionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SessionMapper {

    SessionMapper INSTANCE = Mappers.getMapper(SessionMapper.class);

    TUserSession toTUserSessionBySessionRequest(SessionRequest sessionRequest);

    TUserSession toTUserSessionBySessionDto(SessionDto sessionDto);

    TSession toTSessionBySessionDto(SessionDto sessionDto);

    SessionDto toSessionDto(TUserSession tUserSession);

    SessionDto toSessionDto(TSession tSession);

    List<SessionDto> toSessionDtoList(List<TSession> tSessionList);

    List<SessionResponse> toSessionResponseList(List<TUserSession> tUserSessionList);

}
