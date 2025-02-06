package com.witdata.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户环境表 实体类。
 *
 * @author admin
 * @since 2025-02-06
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_user_environment")
public class TUserEnvironment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Id
    private Long id;

    /**
     * 环境名
     */
    private String name;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 实例ID
     */
    private Long instanceId;

    /**
     * 环境ID
     */
    private Long environmentId;

    /**
     * 容器ID
     */
    private String containerId;

}
