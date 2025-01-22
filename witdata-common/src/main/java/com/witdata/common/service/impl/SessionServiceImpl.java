package com.witdata.common.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.UserSessionBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.MessageDto;
import com.witdata.common.domain.dto.SessionDto;
import com.witdata.common.domain.entity.TUserSession;
import com.witdata.common.domain.vo.UserVo;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.domain.res.SessionResponse;
import com.witdata.common.mapper.SessionMapper;
import com.witdata.common.service.MessageService;
import com.witdata.common.service.SessionService;
import com.witdata.common.service.UserService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {
    private final UserSessionBaseService userSessionBaseService;
    private MessageService messageService;
    private final UserService userService;
    private final IdUtils idUtils;

    @Override
    public SessionDto createSession(SessionDto sessionDto) {
        TUserSession tUserSession = SessionMapper.INSTANCE.toTUserSessionBySessionDto(sessionDto);
        boolean exists = userSessionBaseService.exists(new QueryWrapper()
                .eq("sender_id", sessionDto.getSenderId())
                .eq("receiver_id", sessionDto.getReceiverId()));
        if (exists) throw new GlobalException(Status.SESSIONISEXISTS);
        Long sessionId = idUtils.createId();
        tUserSession.setSessionId(sessionId);
        tUserSession.setId(idUtils.createId());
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
        if (!ObjectUtils.isEmpty(tUserSession)) return SessionMapper.INSTANCE.toSessionDto(tUserSession);
        tUserSession = userSessionBaseService.getOne(new QueryWrapper()
                .eq("sender_id", receiverId)
                .eq("receiver_id", senderId));
        if (!ObjectUtils.isEmpty(tUserSession)) return SessionMapper.INSTANCE.toSessionDto(tUserSession);
        throw new GlobalException(Status.SESSIONNOTFOUND);
    }

    @Override
    public SessionDto getSession(Long sessionId) {
        TUserSession tUserSession = userSessionBaseService.getOne(new QueryWrapper()
                .eq("session_id", sessionId));
        return SessionMapper.INSTANCE.toSessionDto(tUserSession);
    }

    @Override
    public Long getReceiverIdByUserId(Long sessionId, Long userId) {
        SessionDto sessionDto = getSession(sessionId);
        if (ObjectUtils.isEmpty(sessionDto)) throw new GlobalException(Status.SESSIONISEXISTS);
        if (sessionDto.getSenderId().equals(userId)) return sessionDto.getReceiverId();
        return sessionDto.getSenderId();
    }

    public List<SessionDto> getSessionListByUserId(Long userId) {
        List<TUserSession> tUserSessionList = new ArrayList<>();
        List<TUserSession> senderList = userSessionBaseService.list(new QueryWrapper().eq("sender_id", userId));
        List<TUserSession> receiverList = userSessionBaseService.list(new QueryWrapper().eq("receiver_id", userId));
        tUserSessionList.addAll(senderList);
        tUserSessionList.addAll(receiverList);
        return SessionMapper.INSTANCE.toSessionDtoList(tUserSessionList);
    }

    @Override
    public List<SessionResponse> getSessionList() {
        List<SessionResponse> sessionResponseList = new ArrayList<>();
        Long userId = idUtils.getUserIdByRequest();
        List<SessionDto> sessionDtoList = getSessionListByUserId(userId);
        if (CollectionUtils.isEmpty(sessionDtoList)) return List.of();
        sessionDtoList.forEach(sessionDto -> {
            MessageDto latestMessage = messageService.getLatestMessage(sessionDto.getSessionId());
            SessionResponse sessionResponse = SessionResponse.builder()
                    .sessionId(sessionDto.getSessionId())
                    .latestMessage(latestMessage)
                    .build();
            if (sessionDto.getSenderId().equals(userId)) {
                UserVo receiver = userService.getUserVoById(sessionDto.getReceiverId());
                sessionResponse.setReceiver(receiver);
            } else {
                UserVo sender = userService.getUserVoById(sessionDto.getSenderId());
                sessionResponse.setReceiver(sender);
            }
            sessionResponseList.add(sessionResponse);
        });
        return sessionResponseList;
    }

    @Lazy
    @Autowired
    public void setMessageService(MessageService messageService) {
        this.messageService = messageService;
    }
}
