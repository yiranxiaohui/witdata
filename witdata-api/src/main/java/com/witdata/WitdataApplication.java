package com.witdata;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@MapperScan("com.witdata.common.base.mapper")
@EnableTransactionManagement
@EnableAsync
public class WitdataApplication {

    public static void main(String[] args) {
        SpringApplication.run(WitdataApplication.class, args);
    }
}
