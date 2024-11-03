package com.witdata.security.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * DATETIME: 2024/2/7 19:18
 * USER: admin
 **/
@Configuration
@ConfigurationProperties(prefix = "safety.security")
@Data
public class IgnoreUrlsConfiguration {

    private List<String> ignoreUrls;

}
