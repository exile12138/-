package com.atguigu.spzx.file.controller;


import com.atguigu.spzx.file.properties.MinioProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/config")
@RefreshScope
public class ConfigController {
    public final MinioProperties minioProperties;
    private static final Logger logger = LoggerFactory.getLogger(ConfigController.class);
    public ConfigController(MinioProperties minioProperties) {
        this.minioProperties = minioProperties;
    }
    // /config/getMinioProperties
    @RequestMapping("/getMinioProperties")
    public MinioProperties getMinioProperties() {

        logger.info(String.valueOf(minioProperties));
        return minioProperties;
    }
}
