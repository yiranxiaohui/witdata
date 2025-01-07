package com.witdata.framework.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class UserInstanceDto {

    /**
     * 实例ID
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long instanceId;

    private String imageId;

    /**
     * 容器ID
     */
    private String containerId;

    /**
     * 用户ID
     */
    private Long userId;

}
