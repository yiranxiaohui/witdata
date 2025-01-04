package com.witdata.grpc.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class StartContainer {
    private String id;
    private String name;
}
