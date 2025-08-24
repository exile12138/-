package com.atguigu.spzx.file.tools;

import io.minio.*;
import io.minio.errors.*;
import io.minio.messages.Item;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@Component
public class MinioTool {
    //检测文件夹是否存在
    public Boolean checkFolderIsExist(MinioClient minioClient,String bucketName, String folderName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket(bucketName).build());
        if (results.iterator().hasNext()) {
            for (Result<Item> result : results) {
                Item item = result.get();
                if(item.objectName().equals(folderName+'/')){
                    return true;
                }
            }
        }
        return false;
    }
    //检测桶中是否存在某一文件
    public Boolean checkFileIsExist(MinioClient minioClient,String bucketName, String objectName) {
        try {
            minioClient.statObject(
                    StatObjectArgs.builder().bucket(bucketName).object(objectName).build()
            );
        } catch (Exception e) {
            return false;
        }
        return true;
    }
    //检测桶是否可读
    public boolean checkBucketReadability(MinioClient minioClient,String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException, BucketPolicyTooLargeException, JSONException {
        if(minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build())){
            String policy = minioClient.getBucketPolicy(GetBucketPolicyArgs.builder().bucket(bucketName).build());
            return this.containsAction(policy, "s3:GetObject");
        }
        return false;
    }
    //检测桶是否可写
    public boolean checkBucketWritable(MinioClient minioClient,String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException, BucketPolicyTooLargeException, JSONException {
        if(minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build())){
            String policy = minioClient.getBucketPolicy(GetBucketPolicyArgs.builder().bucket(bucketName).build());
            return this.containsAction(policy, "s3:PutObject");
        }
        return false;
    }
    //检测桶是否可删
    public boolean checkBucketRemovable(MinioClient minioClient,String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException, BucketPolicyTooLargeException, JSONException {
        if(minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build())){
            String policy = minioClient.getBucketPolicy(GetBucketPolicyArgs.builder().bucket(bucketName).build());
            return this.containsAction(policy, "s3:DeleteObject");
        }
        return false;
    }

    //检查权限策略中是否包含对应操作
    public boolean containsAction(String policy, String action) throws JSONException {
        JSONObject policyJson = new JSONObject(policy);
        JSONArray statements = policyJson.getJSONArray("Statement");
        for (int i = 0; i < statements.length(); i++) {
            JSONObject statement = statements.getJSONObject(i);
            JSONArray actions = statement.getJSONArray("Action");
            for (int j = 0; j < actions.length(); j++) {
                if (actions.getString(j).equals(action)) {
                    return true;
                }
            }
        }
        return false;
    }
    //获取桶中的数量和大小

    //建立minio连接
    public MinioClient createConnection(String endpoint, String accessKey, String secretKey){
        return MinioClient.builder()
                .endpoint(endpoint)
                .credentials(accessKey, secretKey).build();
    }
}
