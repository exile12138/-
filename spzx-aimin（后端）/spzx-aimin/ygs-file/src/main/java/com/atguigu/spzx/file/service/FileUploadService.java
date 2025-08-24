package com.atguigu.spzx.file.service;

import com.atguigu.spzx.model.entity.system.SysFile;
import io.minio.errors.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CompletableFuture;

public interface FileUploadService {
//    String upload(MultipartFile file);

    String uploadFile(MultipartFile file, String token) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException;

    String upload_folder_file(MultipartFile file, String bucketName, String folderName,String userName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException;

    void test(SysFile sysFile);

    CompletableFuture<String> saveFile(MultipartFile file, SysFile sysFile) throws InterruptedException;
}
