package com.atguigu.spzx.file.service.Impl;

import com.atguigu.spzx.common.exception.GuiguException;
import com.atguigu.spzx.file.mapper.FolderMapper;
import com.atguigu.spzx.file.service.FolderService;
import com.atguigu.spzx.file.tools.MinioTool;
import com.atguigu.spzx.model.entity.system.SysMinio;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import io.minio.*;
import io.minio.errors.*;
import io.minio.messages.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@Service
public class FolderServiceImpl implements FolderService {
    @Autowired
    private FolderMapper folderMapper;
    @Autowired
    private MinioTool minioTool;
    @Override//在桶下创建文件夹
    @Transactional
    public void createFolder(SysMinio sysMinio, String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        // 创建一个minioClient对象
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if (found) {
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(sysMinio.getName() + "/")
                    .stream(new ByteArrayInputStream(new byte[]{}), 0, -1)
                    .build());
            sysMinio.setUrl("http://127.0.0.1:9000/"+sysMinio.getName());
//            folderMapper.createFolder(sysMinio);
        }else {
            throw new GuiguException(ResultCodeEnum.DATA_ERROR);
        }

    }

    @Override
    public void deleteFolder(String folderName, String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        //检测桶是否存在
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if(found){
            //检测文件夹是否存在
            if(minioTool.checkFolderIsExist(minioClient,bucketName,folderName)){
                Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket(bucketName).prefix(folderName+"/").build());
                if (results.iterator().hasNext()) {
                    for (Result<Item> result : results) {
                        Item item = result.get();
                        minioClient.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(item.objectName()).build());
                        // 其他可用的对象属性
                    }
                }
            }
        }
    }


}
