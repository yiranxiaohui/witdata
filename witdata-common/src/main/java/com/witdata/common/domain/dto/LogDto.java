package com.witdata.common.domain.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class LogDto {

    private Long userId;

    private String ip;

    private String type;

    private String content;

}
