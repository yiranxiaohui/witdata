package com.witdata.common.domain.req;

import lombok.*;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SQLCompareRequest {

    private String sql1;

    private String sql2;
}
