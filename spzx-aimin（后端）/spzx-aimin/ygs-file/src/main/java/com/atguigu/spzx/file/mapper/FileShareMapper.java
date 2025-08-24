package com.atguigu.spzx.file.mapper;

import com.atguigu.spzx.model.entity.system.SysShareFile;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FileShareMapper {
    List<SysShareFile> selectAll();
}
