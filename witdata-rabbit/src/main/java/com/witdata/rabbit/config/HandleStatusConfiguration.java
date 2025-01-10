package com.witdata.rabbit.config;

import com.witdata.rabbit.domain.HandleStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class HandleStatusConfiguration {

    @Bean
    public Map<Long, HandleStatus> handleStatusMap() {
        return new HashMap<>();
    }

}
