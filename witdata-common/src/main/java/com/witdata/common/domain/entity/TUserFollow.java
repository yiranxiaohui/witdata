package com.witdata.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关注表 实体类。
 *
 * @author admin
 * @since 2025-03-03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_user_follow")
public class TUserFollow implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 关注ID
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 被关注者ID
     */
    private Long followeeId;

    /**
     * 是否删除
     */
    private Boolean isDel;

}
