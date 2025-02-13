package com.witdata.common.domain.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class VersionDto {

    /**
     * 版本ID
     */
    private Long id;

    /**
     * 版本名
     */
    private String name;

    /**
     * 版本地址
     */
    private String url;

    /**
     * 更新内容
     */
    private String content;

    /**
     * 上传时间
     */
    private LocalDateTime uploadTime;
}
