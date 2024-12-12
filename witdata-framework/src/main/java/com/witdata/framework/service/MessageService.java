package com.witdata.framework.service;

import com.witdata.common.domain.dto.MessageDto;
import com.witdata.framework.domain.dto.MessageListDto;

public interface MessageService {
    MessageListDto getMessageList(Long sessionId);

    void sendMessage(MessageDto message);

    MessageDto getLatestMessage(Long sessionId);
}
