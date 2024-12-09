package com.witdata.common.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TokenDto {

    private String content;

    private String prefix;

    private String header;
}
