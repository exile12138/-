package com.atguigu.spzx.file.controller;

import com.atguigu.spzx.file.service.FileDownloadService;
import com.atguigu.spzx.model.entity.system.SysFile;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import io.minio.errors.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping("/admin/file/minio")
public class FileDownloadController {
    @Autowired
    private FileDownloadService fileDownloadService;
    @PutMapping("/FileDownLoad")
    public Result FileDownLoad(@RequestBody SysFile sysFile) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        System.out.println(sysFile);
        String url=fileDownloadService.search(sysFile);
        System.out.println(url);
        return Result.build(url, ResultCodeEnum.SUCCESS);
    }
    @GetMapping("/FileDownLoad/{bucketName}")
    public Result FileDownLoad_bucketName(@RequestBody SysFile sysFile,
                                          @PathVariable(value = "bucketName")String bucketname) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        String url=fileDownloadService.search_bucket(sysFile,bucketname);
        if(url==null){
            return Result.build(null,ResultCodeEnum.DATA_NOT_FOUND);
        }
        return Result.build(url, ResultCodeEnum.SUCCESS);
    }
    @GetMapping("/FileDownLoad/{bucketName}/{folderName}")
    public Result FileDownLoad_bucketName_FolderName(@RequestBody SysFile sysFile,
                                                     @PathVariable(value = "bucketName")String bucketname,
                                                     @PathVariable(value = "folderName")String foldername) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
//        System.out.println(bucketname);
//        System.out.println(foldername);
        String url=fileDownloadService.search_bucket_folder(sysFile,bucketname,foldername);
        if(url==null){
            return Result.build(null,ResultCodeEnum.DATA_NOT_FOUND);
        }
        return Result.build(url,ResultCodeEnum.SUCCESS);
    }


}
