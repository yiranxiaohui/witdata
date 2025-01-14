package com.witdata.common.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class InstanceDto {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;
    private String name;
    private String ip;
    private Status status;
    private LocalDateTime created;
    private LocalDateTime updated;

    public enum Status {
        Normal,
        Online,
        Offline,
    }
}
