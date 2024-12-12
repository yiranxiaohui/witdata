package com.witdata.framework.service.impl;

import com.alibaba.fastjson2.JSON;
import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.SessionMessageBaseService;
import com.witdata.common.base.service.UserSessionBaseService;
import com.witdata.common.domain.dto.MessageDto;
import com.witdata.common.domain.dto.SessionDto;
import com.witdata.common.domain.dto.UserDto;
import com.witdata.common.domain.entity.TSessionMessage;
import com.witdata.common.domain.vo.UserVo;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.util.DateTimeUtils;
import com.witdata.common.util.MqttUtils;
import com.witdata.framework.domain.dto.MessageListDto;
import com.witdata.framework.mapper.MessageMapper;
import com.witdata.framework.service.MessageService;
import com.witdata.framework.service.SessionService;
import com.witdata.framework.service.UserService;
import com.witdata.framework.utils.IdUtls;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {
    private final SessionMessageBaseService sessionMessageBaseService;
    private final SessionService sessionService;
    private final UserService userService;
    private final IdUtls idUtls;

    @Override
    public MessageListDto getMessageList(Long sessionId) {
        List<TSessionMessage> tSessionMessageList = sessionMessageBaseService.list(new QueryWrapper().eq("session_id", sessionId));
        List<MessageDto> messageDtoList = MessageMapper.INSTANCE.toMessageDtoList(tSessionMessageList);
        SessionDto session = sessionService.getSession(sessionId);
        UserVo receiver = userService.getUserVoById(session.getReceiverId());
        UserVo sender = userService.getUserVoById(session.getSenderId());
        return MessageListDto.builder()
                .receiver(receiver)
                .sender(sender)
                .list(messageDtoList)
                .build();
    }

    @Transactional
    @Override
    public void sendMessage(MessageDto message) {
        TSessionMessage tSessionMessage = MessageMapper.INSTANCE.toTSessionMessage(message);
        tSessionMessage.setId(idUtls.createId());
        tSessionMessage.setSendTime(LocalDateTime.now());
        Long userId = idUtls.getUserIdByRequest();
        Long receiverId = sessionService.getReceiverIdByUserId(message.getSessionId(), userId);
        MqttUtils.sendMessage("/chat/message/"+receiverId, JSON.toJSONString(message));
        sessionMessageBaseService.save(tSessionMessage);
    }

    @Override
    public MessageDto getLatestMessage(Long sessionId) {
        TSessionMessage tSessionMessage = sessionMessageBaseService.getOne(new QueryWrapper().eq("session_id", sessionId).orderBy("send_time"));
        return MessageMapper.INSTANCE.toMessageDto(tSessionMessage);
    }
}
