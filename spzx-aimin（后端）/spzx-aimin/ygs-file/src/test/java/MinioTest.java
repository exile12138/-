import com.atguigu.spzx.file.mapper.FileMapper;
import com.atguigu.spzx.model.entity.system.SysFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import com.atguigu.spzx.common.exception.GuiguException;
import com.atguigu.spzx.file.mapper.MinioMapper;
import com.atguigu.spzx.file.tools.MinioTool;
import com.atguigu.spzx.model.entity.system.SysMinio;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import io.minio.*;
import io.minio.errors.*;
import io.minio.messages.Item;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
@Component
public class MinioTest {
    private final MinioTool minioTool=new MinioTool();
//    @Autowired
//    private FileMapper fileMapper;
//    @Test
//    public void t(){
//        SysFile sysFile=new SysFile(file,url,bucketName);
//        fileMapper.setFile(sysFile);
//    }

    @Test
    public void createBucket() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        SysMinio sysMinio=new SysMinio();
        sysMinio.setName("testbucket");
        sysMinio.setUrl("http://127.0.0.1:9000"+sysMinio.getName());sysMinio.setSortValue(1);sysMinio.setStatus(0);
        // 创建一个minioClient对象
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000","minioadmin","minioadmin");
        boolean found=minioClient.bucketExists(BucketExistsArgs.builder().bucket(sysMinio.getName()).build());
        if (found) {
        } else {
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(sysMinio.getName()).build());
            sysMinio.setUrl("http://127.0.0.1:9000/"+sysMinio.getName());
//            minioMapper.createBucket(sysMinio);
        }
        System.out.println(sysMinio.toString());
    }
    @Test
    public void createFolder() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        SysMinio sysMinio=new SysMinio();
        sysMinio.setName("testfolder");
        sysMinio.setUrl("http://127.0.0.1:9000/testbucket/"+sysMinio.getName());sysMinio.setSortValue(1);sysMinio.setStatus(0);
        // 创建一个minioClient对象
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket("test").build());
        if (found) {
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket("test")
                    .object(sysMinio.getName() + "/")
                    .stream(new ByteArrayInputStream(new byte[]{}), 0, -1)
                    .build());
//            sysMinio.setUrl("http://127.0.0.1:9000/"+sysMinio.getName());
//            minioMapper.createFolder(sysMinio);
        }else {
            throw new GuiguException(ResultCodeEnum.DATA_ERROR);
        }
    }
    @Test
    public void uploadFile() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException, JSONException, BucketPolicyTooLargeException {
        File file=new File("E:\\Pictures\\屏幕截图 2024-02-06 105446.png");
        //"E:\Pictures\屏幕截图 2024-02-06 105446.png"
        FileInputStream fileInputStream=new FileInputStream(file);
        // 创建一个minioClient对象
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket("test").build());
        if (found) {
            if(!minioTool.checkBucketWritable(minioClient,"test")){
                System.out.println(ResultCodeEnum.PERMISSION_ERROR);
                throw new GuiguException(ResultCodeEnum.DATA_ERROR);
            }
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket("test")
                    .object(file.getName())
                    .stream(fileInputStream, file.length(), -1)
                    .build());
//            sysMinio.setUrl("http://127.0.0.1:9000/"+sysMinio.getName());
//            minioMapper.createFolder(sysMinio);
        }else {
            throw new GuiguException(ResultCodeEnum.DATA_ERROR);
        }
    }
    @Test
    public void removeFolder() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        // 创建一个minioClient对象
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        minioClient.removeObject(RemoveObjectArgs.builder()
                .bucket("test")
                .object("Screenshots/QQ截图20240124193534.png")
                .build());
    }
    @Test
    public void removeFile() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        // 创建一个minioClient对象
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        minioClient.removeObject(RemoveObjectArgs.builder()
                .bucket("test")
                .object("屏幕截图 2024-02-08 133449.png")
                .build());
    }
    @Test
    public void deleteBucket() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket("test").build());
        if(found){
            minioClient.removeBucket(RemoveBucketArgs.builder().bucket("test").build());
            System.out.println("true");
        }
    }
    String policyString = "{\"Version\":\"2012-10-17\",\"Statement\":[{\"Effect\":\"Allow\",\"Principal\":{\"AWS\":[\"*\"]}," +
            "\"Action\":[\"s3:GetBucketLocation\",\"s3:ListBucket\",\"s3:ListBucketMultipartUploads\"]," +
            "\"Resource\":[\"arn:aws:s3:::test\"]},{\"Effect\":\"Allow\",\"Principal\":{\"AWS\":[\"*\"]}," +
            "\"Action\":[\"s3:AbortMultipartUpload\",\"s3:DeleteObject\",\"s3:GetObject\",\"s3:ListMultipartUploadParts\",\"s3:PutObject\"]," +
            "\"Resource\":[\"arn:aws:s3:::test/*\"]}]}";
    String readPermissionPolicy="{\"Version\":\"2012-10-17\",\"Statement\":[{\"Effect\":\"Allow\",\"Principal\":{\"AWS\":[\"*\"]}," +
            "\"Action\":[\"s3:GetBucketLocation\",\"s3:ListBucket\",\"s3:ListBucketMultipartUploads\"]," +
            "\"Resource\":[\"arn:aws:s3:::test\"]},{\"Effect\":\"Allow\",\"Principal\":{\"AWS\":[\"*\"]}," +
            "\"Action\":[\"s3:AbortMultipartUpload\",\"s3:GetObject\",\"s3:ListMultipartUploadParts\"]," +
            "\"Resource\":[\"arn:aws:s3:::test/*\"]}]}";
    @Test
    public void GetBucketPolicy() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException, BucketPolicyTooLargeException, JSONException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket("test").build());
        if(found){
            // 获取桶的权限策略
            minioClient.setBucketPolicy(SetBucketPolicyArgs.builder().bucket("test").config(readPermissionPolicy).build());
            String policy = minioClient.getBucketPolicy(GetBucketPolicyArgs.builder().bucket("test").build());

            System.out.println(policy);
            // 检查权限策略中是否包含对应操作
            boolean readPermission = minioTool.containsAction(policy, "s3:GetObject");
            boolean writePermission = minioTool.containsAction(policy, "s3:PutObject");
            boolean deletePermission = minioTool.containsAction(policy, "s3:DeleteObject");
            System.out.println(readPermission);
            System.out.println(writePermission);
            System.out.println(deletePermission);
            // 输出权限信息
            if (readPermission && writePermission) {
                System.out.println("Bucket " + "test" + " permission: R/W");
            } else if (readPermission) {
                System.out.println("Bucket " +"test" + " permission: R");
            } else if (writePermission) {
                System.out.println("Bucket " + "test"+ " permission: W");
            } else {
                System.out.println("Bucket " + "test" + " permission: None");
            }
        }
    }


    //检测文件是否存在
    @Test
    public void isHaveFile() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket("test").build());
        //StatObjectArgs.builder().bucket(bucketName).object(objectName).build()
        boolean found2= minioTool.checkFolderIsExist(minioClient,"test","Screenshots");
        System.out.println(found2);
        if(found){
//            Iterable<Result<Item>> results=minioClient.listObjects(ListObjectsArgs.builder().bucket("test").prefix("").build());
            Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket("test").build());

            if (results.iterator().hasNext()) {
                for (Result<Item> result : results) {
                    Item item = result.get();
                    if(item.objectName().endsWith("/")){
                        listObjectsRecursive(item,minioClient);
                    }else{
                        System.out.println("Object name: " + item.objectName());
                        System.out.println("Object size: " + item.size());
                        System.out.println("Object etag: " + item.etag());
                        System.out.println("Object last modified: " + item.lastModified());
                        System.out.println();
                        //minioClient.removeObject(RemoveObjectArgs.builder()
                        //                .bucket("test")
                        //                .object("屏幕截图 2024-02-08 133449.png")
                        //                .build());
//                        minioClient.removeObject(RemoveObjectArgs.builder().bucket("test").object(item.objectName()).build());
                    }
                    // 其他可用的对象属性
                }
                System.out.println("Bucket " + "test" + " contains files.");
            } else {
                System.out.println("Bucket " + "test" + " does not contain any files.");
            }
        }
    }
    public void listObjectsRecursive(Item items,MinioClient minioClient) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().prefix(items.objectName()).bucket("test").build());
        if (results.iterator().hasNext()) {
            for (Result<Item> result : results) {
                Item item = result.get();
                System.out.println("Object name: " + item.objectName());
                System.out.println("Object size: " + item.size());
                System.out.println("Object etag: " + item.etag());
                System.out.println("Object last modified: " + item.lastModified());
//                minioClient.removeObject(RemoveObjectArgs.builder().bucket("test").object(item.objectName()).build());
                // 其他可用的对象属性
            }
//            System.out.println("Bucket " + "test" + " contains files.");
        } else {
            System.out.println("Bucket " + "test" + " does not contain any files.");
        }
    }
    @Test
    public void objectCount_and_totalSize() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = minioTool.createConnection("http://127.0.0.1:9000", "minioadmin", "minioadmin");
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket("test").build());
        if(found){
            // 初始化对象计数器和大小计数器
            int objectCount = 0;
            long totalSize = 0;

            // 获取桶中的对象列表
            Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket("test").build());
            for (Result<Item> result : results) {
                Item item = result.get();
                objectCount++;
                totalSize += item.size();
            }

            // 将totalSize转换为MiB
            double totalSizeMiB = totalSize / (1024.0 * 1024.0);

            // 输出总的对象数量和大小
            System.out.println("Total objects in bucket " + "test" + ": " + objectCount);
            System.out.printf("Total size of objects in bucket %s: %.2f MiB%n", "test", totalSizeMiB);
        }
    }
}
