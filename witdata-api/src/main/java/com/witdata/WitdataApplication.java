package com.witdata;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.witdata.common.base.mapper")
public class WitdataApplication {

    public static void main(String[] args) {
        SpringApplication.run(WitdataApplication.class, args);
    }
}
