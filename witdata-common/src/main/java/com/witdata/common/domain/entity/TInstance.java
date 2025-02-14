package com.witdata.common.domain.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 实例表 实体类。
 *
 * @author admin
 * @since 2025-02-14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_instance")
public class TInstance implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 实例ID
     */
    @Id
    private Long id;

    /**
     * 实例名字
     */
    private String name;

    /**
     * IP
     */
    private String ip;

    /**
     * 状态
     */
    private String status;

    /**
     * 总内存
     */
    private Long totalMemory;

    /**
     * 已用内存
     */
    private Long usedMemory;

    /**
     * 内存占用率
     */
    @Column("memoryUsage")
    private Integer memoryUsage;

    /**
     * 创建时间
     */
    private LocalDateTime created;

    /**
     * 更新时间
     */
    private LocalDateTime updated;

}
