package com.witdata.common.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VisitTimesVo {
    private List<Long> count = new ArrayList<>();
    private List<String> date = new ArrayList<>();
}
