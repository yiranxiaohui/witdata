package com.witdata.grpc.domain;

import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.witdata.common.serializer.TimestampSerializer;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Container {

    @JSONField(name = "Id")
    private String id;

    @JSONField(name = "Names")
    private List<String> names;

    @JSONField(name = "Image")
    private String image;

    @JSONField(name = "Created")
    @JsonSerialize(using = TimestampSerializer.class)
    private Long created;

    @JSONField(name = "State")
    private String state;

    @JSONField(name = "Status")
    private String status;

    @Override
    public String toString() {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
