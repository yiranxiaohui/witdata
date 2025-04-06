package com.witdata.common.service.community;

import com.witdata.common.domain.dto.CommentLikeDto;

import java.util.List;

/**
 * @author LiuQi
 */
public interface CommentLikeService {
    void likeComment(Long commentId);

    void unlikeComment(Long commentId);

    List<CommentLikeDto> getCommentLikeList();
}
