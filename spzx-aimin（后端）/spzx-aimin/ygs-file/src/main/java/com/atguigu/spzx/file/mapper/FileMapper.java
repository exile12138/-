package com.atguigu.spzx.file.mapper;

import com.atguigu.spzx.model.entity.system.SysFile;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FileMapper {
    void setFile(SysFile sysFile);

    void renameFile(SysFile sysFile);

    List<SysFile> selectALLFiles(String userName);

    List<SysFile> selectFile(String sysFile);

    SysFile selectsameFile(SysFile sysFile);

    void deleteFile(SysFile sysFile);

    SysFile searchFile(String hash);
}
