package com.witdata.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;

import java.io.Serial;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户会话表 实体类。
 *
 * @author admin
 * @since 2024-12-09
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_user_session")
public class TUserSession implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户会话ID
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 发送者ID
     */
    private Long senderId;

    /**
     * 接收者ID
     */
    private Long receiverId;

    /**
     * 会话ID
     */
    private Long sessionId;

}
