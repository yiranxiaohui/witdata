package com.witdata.common.domain.docker;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Filter {
    private List<String> ids;
}
