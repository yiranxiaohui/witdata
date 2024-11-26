package com.witdata.security.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "safety.security")
@Data
public class IgnoreUrlsConfiguration {

    private List<String> ignoreUrls;

}
