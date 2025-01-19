package com.witdata.common.domain.docker;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.*;

@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InstanceImage {

    @JsonSerialize(using = ToStringSerializer.class)
    private Long instanceId;

    private String imageId;

    private String tag;

}
