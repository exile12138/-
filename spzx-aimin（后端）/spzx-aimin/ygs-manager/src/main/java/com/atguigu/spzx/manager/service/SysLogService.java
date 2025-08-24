package com.atguigu.spzx.manager.service;

import com.atguigu.spzx.model.entity.system.SysOperLog;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface SysLogService {
    PageInfo<SysOperLog> selectAllLogs(Integer pageNum, Integer pageSize);
}
