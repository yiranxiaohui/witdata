package com.witdata.framework.mapper;

import com.witdata.common.domain.dto.MessageDto;
import com.witdata.common.domain.entity.TSessionMessage;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MessageMapper {
    MessageMapper INSTANCE = Mappers.getMapper(MessageMapper.class);

    List<MessageDto> toMessageDtoList(List<TSessionMessage> tSessionMessageList);

    TSessionMessage toTSessionMessage(MessageDto messageDto);

    MessageDto toMessageDto(TSessionMessage tSessionMessage);

}
