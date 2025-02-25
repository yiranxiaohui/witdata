package com.witdata.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 环境表 实体类。
 *
 * @author admin
 * @since 2025-02-24
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_environment")
public class TEnvironment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 环境ID
     */
    @Id
    private Long id;

    /**
     * 环境名
     */
    private String name;

    /**
     * 镜像名
     */
    private String imageName;

    /**
     * 容器环境
     */
    private String containerEnv;

    /**
     * 类型
     */
    private String type;

    /**
     * 前置命令
     */
    private String prefixCommand;

    /**
     * 后置命令
     */
    private String suffixCommand;

}
