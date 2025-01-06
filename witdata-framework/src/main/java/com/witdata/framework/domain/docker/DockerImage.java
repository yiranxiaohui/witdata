package com.witdata.framework.domain.docker;

import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.witdata.common.serializer.TimestampSerializer;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DockerImage {
    @JSONField(name = "Id")
    private String id;
    @JSONField(name = "RepoTags")
    private List<String> repoTags;
    @JSONField(name = "RepoDigests")
    private List<String> repoDigests;
    @JSONField(name = "Created")
    @JsonSerialize(using = TimestampSerializer.class)
    private Long created;
}
