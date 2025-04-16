package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCommentLike;
import com.witdata.mysql.base.mapper.CommentLikeBaseMapper;
import com.witdata.mysql.base.service.CommentLikeBaseService;
import org.springframework.stereotype.Service;

/**
 * 评论喜欢表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class CommentLikeBaseServiceImpl extends ServiceImpl<CommentLikeBaseMapper, TCommentLike> implements CommentLikeBaseService {

}
