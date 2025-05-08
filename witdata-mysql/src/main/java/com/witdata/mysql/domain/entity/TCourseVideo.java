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
 * 课程视频表 实体类。
 *
 * @author admin
 * @since 2025-05-09
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_course_video")
public class TCourseVideo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程视频ID
     */
    @Id
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 教师名
     */
    private String teacher;

    /**
     * 链接
     */
    private Long url;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
