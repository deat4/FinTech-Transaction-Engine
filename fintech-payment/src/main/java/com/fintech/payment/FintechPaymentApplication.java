package com.fintech.payment;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients // 🔴 核心：扫描 @FeignClient 接口
@MapperScan("com.fintech.payment.mapper") // 🔴 必须加上这一行，否则无法操作数据库
public class FintechPaymentApplication {
    public static void main(String[] args) {
        SpringApplication.run(FintechPaymentApplication.class, args);
    }
}