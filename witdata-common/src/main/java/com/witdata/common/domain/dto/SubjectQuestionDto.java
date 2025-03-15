package com.witdata.common.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SubjectQuestionDto {

    @JsonSerialize(using = ToStringSerializer.class)
    private Long subjectId;

    private QuestionDto question;

}
