package com.witdata.common.domain.docker;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
@Builder
public class InstanceImage {

    private final Long instanceId;

    private final String imageId;

}
