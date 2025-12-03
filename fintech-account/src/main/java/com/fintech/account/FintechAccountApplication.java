package com.fintech.account;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient // 开启服务注册发现
@MapperScan("com.fintech.account.mapper") // 扫描 Mybatis Mapper 接口
public class FintechAccountApplication {

    public static void main(String[] args) {
        SpringApplication.run(FintechAccountApplication.class, args);
    }
}