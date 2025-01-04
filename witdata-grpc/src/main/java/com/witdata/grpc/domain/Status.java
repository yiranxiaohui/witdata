package com.witdata.grpc.domain;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Status {
    private String data;
}
