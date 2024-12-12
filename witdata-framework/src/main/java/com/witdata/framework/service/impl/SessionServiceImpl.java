package com.witdata.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.UserSessionBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.SessionDto;
import com.witdata.common.domain.entity.TUserSession;
import com.witdata.common.exception.GlobalException;
import com.witdata.framework.mapper.SessionMapper;
import com.witdata.framework.service.SessionService;
import com.witdata.framework.utils.IdUtls;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {
    private final UserSessionBaseService userSessionBaseService;
    private final IdUtls idUtls;

    @Override
    public SessionDto createSession(SessionDto sessionDto) {
        TUserSession tUserSession = SessionMapper.INSTANCE.toTUserSessionBySessionDto(sessionDto);
        boolean exists = userSessionBaseService.exists(new QueryWrapper()
                .eq("sender_id", sessionDto.getSenderId())
                .eq("receiver_id", sessionDto.getReceiverId()));
        if (exists) throw new GlobalException(Status.SESSIONISEXISTS);
        Long sessionId = idUtls.createId();
        tUserSession.setSessionId(sessionId);
        tUserSession.setId(idUtls.createId());
        boolean save = userSessionBaseService.save(tUserSession);
        if (!save) throw new GlobalException(Status.CREATESESSIONERROR);
        sessionDto.setSessionId(sessionId);
        return sessionDto;
    }

    @Override
    public SessionDto getSession(Long senderId, Long receiverId) {
        TUserSession tUserSession = userSessionBaseService.getOne(new QueryWrapper()
                .eq("sender_id", senderId)
                .eq("receiver_id", receiverId));
        if (ObjectUtils.isEmpty(tUserSession)) {
            TUserSession tUserSession1 = userSessionBaseService.getOne(new QueryWrapper()
                .eq("sender_id", receiverId)
                .eq("receiver_id", senderId));
            return SessionMapper.INSTANCE.toSessionDto(tUserSession1);
        }
        return SessionMapper.INSTANCE.toSessionDto(tUserSession);
    }

    @Override
    public SessionDto getSession(Long sessionId) {
        TUserSession tUserSession = userSessionBaseService.getOne(new QueryWrapper()
                .eq("session_id", sessionId));
        return SessionMapper.INSTANCE.toSessionDto(tUserSession);
    }

    @Override
    public List<SessionDto> getSessionList() {
        List<TUserSession> tUserSessionList = new ArrayList<>();
        Long userId = idUtls.getUserIdByRequest();
        List<TUserSession> senderList = userSessionBaseService.list(new QueryWrapper().eq("sender_id", userId));
        List<TUserSession> receiverList = userSessionBaseService.list(new QueryWrapper().eq("receiver_id", userId));
        tUserSessionList.addAll(senderList);
        tUserSessionList.addAll(receiverList);
        return SessionMapper.INSTANCE.toSessionDtoList(tUserSessionList);
    }
}
