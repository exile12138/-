package com.atguigu.spzx.file.controller;

import com.atguigu.spzx.file.service.MinioService;
import com.atguigu.spzx.model.entity.system.SysMinio;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import io.minio.errors.*;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.compress.utils.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

@RestController
@RequestMapping("/admin/file/minio")
public class MinioController {
    @Autowired
    private MinioService minioService;
    //查询所有桶
    @GetMapping("/findAll")
    public Result findAll(){
        List<SysMinio> sysMinioList=minioService.findAll();
        return Result.build(sysMinioList,ResultCodeEnum.SUCCESS);
    }
    //创建桶
    @PostMapping("/createBucket")
    public Result createBucket(@RequestBody SysMinio sysMinio) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        minioService.createBucket(sysMinio);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
    //删除桶
    @DeleteMapping("/deleteBucket")
    public Result deleteBucket(@RequestBody SysMinio sysMinio) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        minioService.deleteBucket(sysMinio);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
