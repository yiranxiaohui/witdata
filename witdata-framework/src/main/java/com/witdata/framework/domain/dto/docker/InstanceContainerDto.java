package com.witdata.framework.domain.dto.docker;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InstanceContainerDto {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long instanceId;

    private String containerId;
}
