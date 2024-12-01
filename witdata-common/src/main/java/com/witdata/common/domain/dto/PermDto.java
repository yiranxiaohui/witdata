package com.witdata.common.domain.dto;


import lombok.*;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermDto {

    /**
     * 权限名
     */
    private String name;
    /**
     * 权限编码
     */
    private String code;
    /**
     * 权限路径
     */
    private String path;
    /**
     * 权限级别
     */
    private Integer level;
}
