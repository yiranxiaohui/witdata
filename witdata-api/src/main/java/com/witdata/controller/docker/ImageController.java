package com.witdata.controller.docker;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.framework.domain.docker.DockerImage;
import com.witdata.framework.service.docker.DockerImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/docker/image")
@RequiredArgsConstructor
public class ImageController {
    private final DockerImageService dockerImageService;

    @GetMapping("/list")
    public Result<List<DockerImage>> getImageList(@RequestParam("instanceId")  Long instanceId) {
        List<DockerImage> imageList = dockerImageService.getImageList(instanceId);
        return Result.ok(Status.SUCCESS, imageList);
    }

}
