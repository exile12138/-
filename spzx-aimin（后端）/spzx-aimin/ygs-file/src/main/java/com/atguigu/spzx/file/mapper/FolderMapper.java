package com.atguigu.spzx.file.mapper;

import com.atguigu.spzx.model.entity.system.SysMinio;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FolderMapper {
    void createFolder(SysMinio sysMinio);
}
