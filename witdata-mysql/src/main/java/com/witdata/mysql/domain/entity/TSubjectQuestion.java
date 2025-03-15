package com.witdata.mysql.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 题单题目表 实体类。
 *
 * @author admin
 * @since 2025-03-14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_subject_question")
public class TSubjectQuestion implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Id
    private Long id;

    /**
     * 题单ID
     */
    private Long subjectId;

    /**
     * 题目ID
     */
    private Long questionId;

    /**
     * 加入时间
     */
    private LocalDateTime joined;

}
