package com.witdata.common.mapper;

import com.witdata.common.domain.dto.CommentLikeDto;
import com.witdata.mysql.domain.entity.TCommentLike;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author LiuQi
 */
@Mapper
public interface CommentLikeMapper {
    CommentLikeMapper INSTANCE = Mappers.getMapper(CommentLikeMapper.class);

    List<CommentLikeDto> toCommentLikeDtoList(List<TCommentLike> tCommentLikeList);
}
