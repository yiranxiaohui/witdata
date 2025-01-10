package com.witdata.controller.ping;

import com.witdata.common.domain.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PingController {

    @GetMapping("/ping")
    public Result<String> pingRabbitMQ() {
        return Result.ok("hello");
    }

}
