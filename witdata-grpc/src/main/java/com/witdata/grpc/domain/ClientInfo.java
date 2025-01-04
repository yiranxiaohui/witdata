package com.witdata.grpc.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

@Data
public class ClientInfo {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;
    private String ip;
    private String updated;
    private Integer status;
}
