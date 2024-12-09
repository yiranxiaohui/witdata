package com.witdata.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FollowDto {
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 被关注者ID
     */
    private Long followeeId;

}
