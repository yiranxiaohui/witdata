package com.witdata.common.domain.docker;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.witdata.common.serializer.TimestampSerializer;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@Builder
@ToString
public class Container {

    private String id;

    private String name;

    private String image;

    @JsonSerialize(using = TimestampSerializer.class)
    private Long created;

    private String state;

    private ContainerStatus status;
}
