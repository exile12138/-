package com.atguigu.spzx.file.controller;

import com.atguigu.spzx.file.service.FolderService;
import com.atguigu.spzx.file.service.MinioService;
import com.atguigu.spzx.model.entity.system.SysMinio;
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
public class FolderController {
    @Autowired
    private FolderService folderService;
    //创建文件夹
    @PostMapping("/createFolder/{bucketName}")
    public Result createFolder(@RequestBody SysMinio sysMinio,
                               @PathVariable(value = "bucketName") String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        System.out.println(sysMinio);
        folderService.createFolder(sysMinio,bucketName);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
    //删除文件夹
    @PostMapping("/deleteFolder/{bucketName}/{folderName}")
    public Result deleteFolder(@PathVariable(value = "folderName") String folderName,
                               @PathVariable(value = "bucketName") String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {

        folderService.deleteFolder(folderName,bucketName);
        return Result.build(null,ResultCodeEnum.DATA_ERROR);
    }
}
