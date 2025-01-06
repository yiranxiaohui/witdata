package com.witdata.framework.domain.dto.docker;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.validation.annotation.Validated;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Validated
public class InstanceContainerDto {
    @JsonSerialize(using = ToStringSerializer.class)
    @NotNull
    private Long instanceId;

    private String containerId;

    private String executeId;

    private String command;
}
