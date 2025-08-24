package com.atguigu.spzx.file.service.Impl;

import com.atguigu.spzx.file.service.FileDownloadService;
import com.atguigu.spzx.file.tools.MinioTool;
import com.atguigu.spzx.model.entity.system.SysFile;
import io.minio.*;
import io.minio.errors.*;
import io.minio.messages.Bucket;
import io.minio.messages.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class FileDownloadServiceImpl implements FileDownloadService {
    @Autowired
    private MinioTool minioTool;

    @Override
    //搜索文件，返回地址
    public String search(SysFile sysFile) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        // 获取预签名URL
        String presignedUrl = minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .method(io.minio.http.Method.GET) // 下载方法
                        .bucket(sysFile.getBucket_name())
                        .object(sysFile.getName())
                        .expiry(15, TimeUnit.MINUTES) // 链接有效期
                        .build());
        return presignedUrl;
        // 获取MinIO中所有桶的名称
//        List<Bucket> buckets = minioClient.listBuckets();
//        for (Bucket bucket : buckets) {
//            Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket(bucket.name()).build());
//            if (results.iterator().hasNext()) {
//                for (Result<Item> result : results) {
//                    Item item = result.get();
//                    //如果是文件夹，向文件夹里面搜素
//                    if (item.objectName().endsWith("/")) {
//                        String a=listObjectsRecursive(item, minioClient,sysFile);
//                        if(a!=null){
//
//                            return "http://127.0.0.1:9000/"+bucket.name()+"/"+item.objectName()+a;
//                        }
//                    } else {
//                        if(item.objectName().equals(sysFile.getName())){
//                            return "http://127.0.0.1:9000/"+bucket.name()+"/"+sysFile.getName();
//                        }
//                    }
//                }
//            }
//        }
//        return null;
    }
    //在桶中搜索文件，返回地址
    @Override
    public String search_bucket(SysFile sysFile, String bucketname) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean fonud=minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketname).build());
        if(fonud){
            Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket(bucketname).build());
            if (results.iterator().hasNext()) {
                for (Result<Item> result : results) {
                    Item item = result.get();
                    //如果是文件夹，向文件夹里面搜素
                    if (item.objectName().endsWith("/")) {
                        String a=listObjectsRecursive(item, minioClient,sysFile);
                        if(a!=null){
                            return "http://127.0.0.1:9000/"+bucketname+"/"+item.objectName()+a;
                        }
                    } else {
                        if(item.objectName().equals(sysFile.getName())){
                            return "http://127.0.0.1:9000/"+bucketname+"/"+sysFile.getName();
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override
    public String search_bucket_folder(SysFile sysFile, String bucketname, String foldername) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean fonud=minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketname).build());
        if(fonud){
            if(minioTool.checkFolderIsExist(minioClient,bucketname,foldername)){
                Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().prefix(foldername+'/').bucket(bucketname).build());
                if(results.iterator().hasNext()){
                    for(Result<Item> result:results){
                        Item item=result.get();
//                        System.out.println(item.objectName());
                        if((foldername+'/'+sysFile.getName()).equals(item.objectName())){
                            return "http://127.0.0.1:9000/"+bucketname+"/"+foldername+"/"+item.objectName();
                        }
                    }
                }
            }
        }
        return null;
    }

    private String listObjectsRecursive(Item items,MinioClient minioClient,SysFile sysFile) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().prefix(items.objectName()).bucket("test").build());
        if (results.iterator().hasNext()) {
            for (Result<Item> result : results) {
                Item item = result.get();
                if(sysFile.getName().equals(item.objectName())){
                    return item.objectName();
                }
            }
        }
        return null;
    }
}