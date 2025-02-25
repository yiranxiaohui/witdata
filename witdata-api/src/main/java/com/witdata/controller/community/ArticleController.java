package com.witdata.controller.community;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.ArticleDto;
import com.witdata.common.service.community.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/community/article")
@RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;

    @GetMapping("/list")
    public Result<List<ArticleDto>> getArticleList(@RequestParam("communityId") Long communityId) {
        List<ArticleDto> articleList = articleService.getArticleList(communityId);
        return Result.ok(Status.SUCCESS, articleList);
    }

    @GetMapping("/list/tag")
    public Result<List<ArticleDto>> getArticleListByTagId(@RequestParam("communityId") Long communityId, @RequestParam("tagId") Long tagId) {
        List<ArticleDto> articleList = articleService.getArticleListByTagId(communityId, tagId);
        return Result.ok(Status.SUCCESS, articleList);
    }

}
