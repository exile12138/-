package com.atguigu.spzx.file.service.Impl;

import com.atguigu.spzx.common.exception.GuiguException;
import com.atguigu.spzx.file.mapper.MinioMapper;
import com.atguigu.spzx.file.service.MinioService;
import com.atguigu.spzx.file.tools.MinioTool;
import com.atguigu.spzx.model.entity.system.SysMinio;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import io.minio.errors.*;
import io.minio.messages.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import io.minio.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

@Service
public class MinioServiceImpl implements MinioService {
    @Autowired
    private MinioMapper minioMapper;
    @Autowired
    private MinioTool minioTool;
    @Override
    public List<SysMinio> findAll() {
        return minioMapper.findAll();
    }
    // 创建一个minioClient对象
//       MinioClient minioClient =
//                MinioClient.builder()
//                        .endpoint("http://127.0.0.1:9000")
//                        .credentials("minioadmin", "minioadmin").build();
    @Override//创建桶
    @Transactional
    public void createBucket(SysMinio sysMinio) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        if (sysMinio==null){
            throw new GuiguException(ResultCodeEnum.DATA_ERROR);
        }

        // 创建一个minioClient对象
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000","minioadmin","minioadmin");
        boolean found=minioClient.bucketExists(BucketExistsArgs.builder().bucket(sysMinio.getName()).build());
        if (found) {
        } else {
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(sysMinio.getName()).build());
            sysMinio.setUrl("http://127.0.0.1:9000/"+sysMinio.getName());
            minioMapper.createBucket(sysMinio);
        }
    }


    //删除桶
    @Override
    public void deleteBucket(SysMinio sysMinio) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000","minioadmin","minioadmin");
        if(sysMinio.getAttribute()!=0){
            return;
        }
        //检测桶是否存在
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(sysMinio.getName()).build());
        System.out.println(found);
        if(found){
            deleteFile(minioClient,sysMinio.getName());
            minioClient.removeBucket(RemoveBucketArgs.builder().bucket(sysMinio.getName()).build());

        }
    }
    private void deleteFile(MinioClient minioClient,String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if(found){
            Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket(bucketName).build());
            if (results.iterator().hasNext()) {
                for (Result<Item> result : results) {
                    Item item = result.get();
                    if(item.objectName().endsWith("/")){
                        listObjectsRecursive(item,minioClient,bucketName);
                    }else{
                        minioClient.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(item.objectName()).build());
                    }
                }
//                System.out.println("Bucket " + "test" + " contains files.");
            }
//            else {
//                System.out.println("Bucket " + "test" + " does not contain any files.");
//            }
        }
    }
    private void listObjectsRecursive(Item items,MinioClient minioClient,String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().prefix(items.objectName()).bucket(bucketName).build());
        if (results.iterator().hasNext()) {
            for (Result<Item> result : results) {
                Item item = result.get();
                minioClient.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(item.objectName()).build());
            }
        }
//        else {
//            System.out.println("Bucket " + "test" + " does not contain any files.");
//        }
    }

}
