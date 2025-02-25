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
 * 社区表 实体类。
 *
 * @author admin
 * @since 2025-02-25
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_community")
public class TCommunity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 社区ID
     */
    @Id
    private Long id;

    /**
     * 社区名
     */
    private String name;

    /**
     * 社区图片地址
     */
    private String url;

    /**
     * 社区介绍
     */
    private String description;

    /**
     * 成员称号
     */
    private String title;

    /**
     * 删除标志（0存在、1删除）
     */
    private Boolean delFlag;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 创建者
     */
    private Long creator;

    /**
     * 备注
     */
    private String remark;

}
