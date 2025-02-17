package com.witdata.common.domain.dto;

import lombok.*;

@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CodeRunDto {

    private Long id;

    private String content;

}
