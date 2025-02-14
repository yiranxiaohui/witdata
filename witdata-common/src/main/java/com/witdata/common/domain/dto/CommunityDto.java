package com.witdata.common.domain.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CommunityDto {

    private Long id;

    private String name;

    private String url;
}
