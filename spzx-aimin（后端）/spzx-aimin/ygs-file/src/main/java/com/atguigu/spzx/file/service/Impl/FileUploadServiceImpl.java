package com.atguigu.spzx.file.service.Impl;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.file.mapper.FileMapper;
import com.atguigu.spzx.file.service.FileService;
import com.atguigu.spzx.file.service.FileUploadService;
import com.atguigu.spzx.file.tools.CalFileHash;
import com.atguigu.spzx.file.tools.MinioTool;
import com.atguigu.spzx.model.entity.system.SysFile;
import com.atguigu.spzx.model.entity.system.SysUser;
import io.minio.*;
import io.minio.errors.*;
import io.minio.PutObjectArgs;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
public class FileUploadServiceImpl implements FileUploadService {
    @Autowired
    private FileMapper fileMapper;
    @Autowired
    private FileService fileService;
    @Autowired
    private MinioTool minioTool;
    @Autowired
    private RedisTemplate<String,String> redisTemplate;
    @Override//上传文件
    @Transactional
    public String uploadFile(MultipartFile file, String token) {
        //计算file文件哈希值
        String hash = CalFileHash.calculateMD5(file);
        SysFile sysFile=fileService.searchFile(hash);
        if(sysFile!=null){
            return sysFile.getUrl();
        }
        try {
            SysUser sysUser= JSON.parseObject(redisTemplate.opsForValue().get("user:login"+token),SysUser.class);
            MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000","minioadmin","minioadmin");
            boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(sysUser.getUserName()).build());
            if(!found){
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(sysUser.getUserName()).build());
            }
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(sysUser.getUserName())
                    .object(file.getOriginalFilename())
                    .stream(file.getInputStream(), file.getSize(), -1)
                    .build());
            String url="http://127.0.0.1:9000/"+sysUser.getUserName()+"/"+file.getOriginalFilename();
            sysFile=new SysFile();
            sysFile.setName(file.getOriginalFilename());
            sysFile.setUrl(url);sysFile.setBucket_name(sysUser.getUserName());
            sysFile.setStatus(1);sysFile.setOwner_name(sysUser.getUserName());
            fileMapper.setFile(sysFile);
            return url;
        }catch (Exception e){
            log.error("上传文件出错："+e.getMessage());
            return null;
        }
//        sysFile=new SysFile();
//
//        fileMapper.setFile(sysFile);
//        return null;

    }

    @Override
    public String upload_folder_file(MultipartFile file, String bucketName, String folderName,String userName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000","minioadmin","minioadmin");
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if(found){
            if(minioTool.checkFolderIsExist(minioClient,bucketName,folderName)){
                minioClient.putObject(PutObjectArgs.builder()
                        .bucket(bucketName)
                        .object(file.getOriginalFilename())
                        .object(folderName+'/'+file.getOriginalFilename())
                        .stream(file.getInputStream(),file.getSize(),-1)
                        .build());
                String url="http://127.0.0.1:9000/"+bucketName+"/"+file.getOriginalFilename();
                SysFile sysFile=new SysFile();
                sysFile.setName(file.getOriginalFilename());
                sysFile.setUrl(url);sysFile.setBucket_name(bucketName);
                sysFile.setStatus(1);sysFile.setOwner_name(userName);
                fileMapper.setFile(sysFile);
                return url;
            }
        }
        return null;
    }

    @Override
    public void test(SysFile sysFile) {
        fileMapper.setFile(sysFile);
    }

    @Override
    @Async("asyncExecutor")
    public CompletableFuture<String> saveFile(MultipartFile file, SysFile sysFile) throws InterruptedException {
        //计算file文件哈希值
        String hash = CalFileHash.calculateMD5(file);
        SysFile temp=fileService.searchFile(hash);
        Thread.sleep(3000);
        if(temp!=null){
            System.out.println(temp.toString());
            return CompletableFuture.completedFuture(temp.getUrl());
//            return temp.getUrl();
        }

        return CompletableFuture.completedFuture("");
    }

}
