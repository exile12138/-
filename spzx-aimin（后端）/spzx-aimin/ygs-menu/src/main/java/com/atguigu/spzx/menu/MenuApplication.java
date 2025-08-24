package com.atguigu.spzx.menu;

import com.atguigu.spzx.menu.properties.MinioProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
@Slf4j
@EnableDiscoveryClient
@EnableConfigurationProperties(value = { MinioProperties.class})
public class MenuApplication {
    public static void main(String[] args){
        SpringApplication.run(MenuApplication.class,args);
    }
}
