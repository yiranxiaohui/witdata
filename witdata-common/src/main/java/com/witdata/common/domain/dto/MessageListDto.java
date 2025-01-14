package com.witdata.common.domain.dto;

import com.witdata.common.domain.vo.UserVo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageListDto {

    private UserVo sender;

    private UserVo receiver;

    private List<MessageDto> list;

}
