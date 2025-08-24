package com.atguigu.spzx.file.mapper;

import com.atguigu.spzx.model.entity.system.SysMinio;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MinioMapper {

    void createBucket(SysMinio sysMinio);


    List<SysMinio> findAll();

}
