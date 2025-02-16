package com.witdata.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 应用版本表 实体类。
 *
 * @author admin
 * @since 2025-02-15
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_version")
public class TVersion implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 版本ID
     */
    @Id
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
