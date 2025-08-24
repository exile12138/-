package com.atguigu.spzx.dept.mapper;

import com.atguigu.spzx.model.entity.system.SysOperLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysLogMapper {

    void insert(SysOperLog sysOperLog);
}
