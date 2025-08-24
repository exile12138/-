package com.atguigu.spzx.file.service.Impl;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.file.mapper.FileMapper;
import com.atguigu.spzx.file.service.FileService;
import com.atguigu.spzx.file.tools.MinioTool;
import com.atguigu.spzx.model.entity.system.SysFile;
import com.atguigu.spzx.model.entity.system.SysUser;
import io.minio.BucketExistsArgs;
import io.minio.MinioClient;
import io.minio.errors.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Objects;

@Service
public class FileServiceImpl implements FileService {
    @Autowired
    private FileMapper fileMapper;
    @Autowired
    private MinioTool minioTool;
    @Autowired
    private RedisTemplate<String,String> redisTemplate;
    @Override
    public boolean renameFile(SysFile sysFile) {
        SysFile sysFile1= fileMapper.selectsameFile(sysFile);
        if(sysFile1!=null&& Objects.equals(sysFile1.getStatus(), sysFile.getStatus())){
            return false;
        }
        fileMapper.renameFile(sysFile);
        return true;
    }

    @Override
    public List<SysFile> selectALLFiles(String token) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        String s=redisTemplate.opsForValue().get("user:login"+token);
        SysUser sysUser=JSON.parseObject(s,SysUser.class);
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000","minioadmin","minioadmin");
        boolean found=minioClient.bucketExists(BucketExistsArgs.builder().bucket(sysUser.getUserName()).build());
        if(found){
            return fileMapper.selectALLFiles(sysUser.getUserName());
        }
        return null;
    }

    @Override
    public List<SysFile> selectFile(String name) {
        return fileMapper.selectFile(name);
    }

    @Override
    public void deleteFile(SysFile sysFile) {
        fileMapper.deleteFile(sysFile);
    }

    @Override
    public SysFile searchFile(String hash) {
        return fileMapper.searchFile(hash);
    }
}
