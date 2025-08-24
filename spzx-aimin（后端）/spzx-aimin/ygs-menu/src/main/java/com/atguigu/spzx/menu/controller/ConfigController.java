package com.atguigu.spzx.menu.controller;


import com.atguigu.spzx.menu.properties.MinioProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/config")
@RefreshScope
public class ConfigController {
    public final MinioProperties minioProperties;

    public ConfigController(MinioProperties minioProperties) {
        this.minioProperties = minioProperties;
    }
    // /config/getMinioProperties
    @RequestMapping("/getMinioProperties")
    public MinioProperties getMinioProperties() {
        System.out.println(minioProperties);
        return minioProperties;
    }
}
