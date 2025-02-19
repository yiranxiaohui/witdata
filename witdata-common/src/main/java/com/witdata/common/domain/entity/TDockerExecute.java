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
 * Docker终端表 实体类。
 *
 * @author admin
 * @since 2025-02-19
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_docker_execute")
public class TDockerExecute implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 终端ID
     */
    @Id
    private String id;

    /**
     * 实例ID
     */
    private Long instanceId;

    /**
     * 容器ID
     */
    private String containerId;

    /**
     * 创建时间
     */
    private LocalDateTime created;

}
