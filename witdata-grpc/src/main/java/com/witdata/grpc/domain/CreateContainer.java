package com.witdata.grpc.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class CreateContainer {
    private String image;
    private String name;
}
