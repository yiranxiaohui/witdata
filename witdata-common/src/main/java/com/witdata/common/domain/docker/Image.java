package com.witdata.common.domain.docker;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.witdata.common.serializer.TimestampSerializer;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Image {
    private String id;
    private String tag;
    private String digest;
    @JsonSerialize(using = TimestampSerializer.class)
    private Long created;
}
