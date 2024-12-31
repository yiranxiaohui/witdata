package com.witdata.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户Docker表 实体类。
 *
 * @author admin
 * @since 2024-12-30
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_user_docker")
public class TUserDocker implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Docker容器ID
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 容器名
     */
    private String name;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 容器状态
     */
    private Integer status;

    /**
     * 是否删除
     */
    private Boolean delFlag;

    /**
     * 创建时间
     */
    private LocalDateTime created;

    /**
     * 更新时间
     */
    private LocalDateTime updated;

}
