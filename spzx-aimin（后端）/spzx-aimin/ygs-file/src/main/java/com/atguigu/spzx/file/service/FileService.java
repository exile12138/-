package com.atguigu.spzx.file.service;

import com.atguigu.spzx.model.entity.system.SysFile;
import com.atguigu.spzx.model.entity.system.SysUser;
import io.minio.errors.*;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

public interface FileService {
    boolean renameFile(SysFile sysFile);

    List<SysFile> selectALLFiles(String token) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException;

    List<SysFile> selectFile(String name);

    void deleteFile(SysFile sysFile);
    SysFile searchFile(String hash);
}
