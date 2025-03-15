package com.witdata.common.domain.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class QuestionDto {

    private Long id;

    private String title;

    private String type;

    private String answer;

    private LocalDateTime created;

    private LocalDateTime updated;
}
