package com.atguigu.spzx.file.controller;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.file.service.FileService;
import com.atguigu.spzx.model.entity.system.SysFile;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import io.minio.errors.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

@RestController
@RequestMapping("/admin/file/minio")
public class FileController {
    @Autowired
    private FileService fileService;
//    @Autowired
//    private RedisTemplate redisTemplate;
    //重命名
    @PutMapping("/renameFile")
    public Result renameFile(@RequestBody SysFile sysFile) {
        System.out.println(sysFile);
        if(sysFile.getStatus()!=1){
            sysFile.setStatus(0);
        }
        boolean b=fileService.renameFile(sysFile);
        if(!b){
            return Result.build(null,ResultCodeEnum.DATA_IS_EXISTS);
        }
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
    @GetMapping("/selectALLFiles")
    //查询桶下的所有文件和文件夹
    public Result selectALLFiles(@RequestHeader(name = "token") String token) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        System.out.println(token);
//        SysUser sysUser= JSON.parseObject(token,SysUser.class);
        List<SysFile> sysFileList=fileService.selectALLFiles(token);
        return Result.build(sysFileList, ResultCodeEnum.SUCCESS);
    }
    @PutMapping("/selectFile")
    public Result selectFile(@RequestBody SysFile sysFile){
        System.out.println(sysFile);
        List<SysFile> sysFileList=fileService.selectFile(sysFile.getName());
        return Result.build(sysFileList, ResultCodeEnum.SUCCESS);
    }
    @DeleteMapping("/deleteFile")
    public Result deleteFile(@RequestBody SysFile sysFile){
        System.out.println(sysFile);
        fileService.deleteFile(sysFile);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
