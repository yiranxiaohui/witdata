package com.witdata.common.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.*;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommunityMemberDto {

    @JsonSerialize(using = ToStringSerializer.class)
    private Long communityId;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long userId;

}
