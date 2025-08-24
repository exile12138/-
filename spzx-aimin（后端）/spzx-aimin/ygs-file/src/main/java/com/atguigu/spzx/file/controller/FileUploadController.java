package com.atguigu.spzx.file.controller;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.file.config.AsyncConfig;
import com.atguigu.spzx.file.service.FileUploadService;
import com.atguigu.spzx.model.entity.system.SysFile;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import io.minio.errors.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.atguigu.spzx.model.vo.common.Result;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import static com.atguigu.spzx.file.tools.CalFileHash.calculateMD5;
@RestController
@RequestMapping("/admin/file/minio")
@Slf4j
public class FileUploadController {
    @Autowired
    private FileUploadService fileUploadService;
    @Autowired
    private AsyncConfig asyncConfig;
    @PostMapping("/fileUpload")
    public Result uploadFile(MultipartFile file,
                             @RequestHeader(name = "token") String token) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
//        SysUser sysUser= JSON.parseObject(token,SysUser.class);
        System.out.println(file.getOriginalFilename());
        System.out.println(token);
        String url=fileUploadService.uploadFile(file,token);
        return Result.build(url, ResultCodeEnum.SUCCESS);
    }

    @PostMapping("/fileUpload/{bucketName}/{folderName}")
    public Result upload_folder_file(MultipartFile file,
                                     @PathVariable(value = "folderName") String folderName,
                                     @PathVariable(value = "bucketName") String bucketName,
                                     @RequestHeader(name = "token") String token) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        SysUser sysUser= JSON.parseObject(token,SysUser.class);
        String url=fileUploadService.upload_folder_file(file,bucketName,folderName,sysUser.getUserName());
        if(url==null){
            return Result.build(null, ResultCodeEnum.PERMISSION_ERROR);
        }
        return Result.build(url, ResultCodeEnum.SUCCESS);
    }
    @PostMapping(value = "/test")
    public Result test(@RequestPart("file") MultipartFile file,
                       @RequestPart("sysFile") SysFile sysFile) throws InterruptedException {
        System.out.println(file.getOriginalFilename());
        System.out.println(file.getSize());
        System.out.println(sysFile.toString());
        String md5 = calculateMD5(file);
//        asyncConfig.asyncExecutor().execute(()->{
//            fileUploadService.test(sysFile);
//        });
        CompletableFuture<String> url= fileUploadService.saveFile(file, sysFile);
        try {
            url.get(2, TimeUnit.SECONDS);
        } catch (Exception e){
            log.error("上传文件出错："+e.getMessage());
            return Result.build(e.getMessage(), ResultCodeEnum.TIME_OUT);
        }
        return Result.build(url, ResultCodeEnum.SUCCESS);
    }

}
