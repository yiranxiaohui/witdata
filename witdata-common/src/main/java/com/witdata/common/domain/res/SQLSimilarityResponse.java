package com.witdata.common.domain.res;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class SQLSimilarityResponse {

    private Float similarity;

    private String sql1;

    private String sql2;

}
