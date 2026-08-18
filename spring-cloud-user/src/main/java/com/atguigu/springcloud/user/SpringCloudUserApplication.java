package com.atguigu.springcloud.user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@EnableDiscoveryClient //这是一个通用的注解，使用Eureka、Nacos、Zookeeper作为注册中心都可以使用该注解
@MapperScan(basePackages = "com.atguigu.springcloud.user.mapper")
@SpringBootApplication
public class SpringCloudUserApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringCloudUserApplication.class, args);
    }
}
