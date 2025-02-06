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
 * 权限表 实体类。
 *
 * @author admin
 * @since 2025-02-06
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_perm")
public class TPerm implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 权限ID
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 权限名称
     */
    private String name;

    /**
     * 权限编码
     */
    private String code;

    /**
     * 路径
     */
    private String path;

    /**
     * 权限级别
     */
    private Integer level;

    /**
     * 权限状态（true正常、false停用）
     */
    private Boolean status;

    /**
     * 删除标志（false存在、true删除）
     */
    private Boolean delFlag;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 创建者ID
     */
    private Long createBy;

    /**
     * 备注
     */
    private String remark;

}
