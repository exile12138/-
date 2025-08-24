package com.atguigu.spzx.manager.service.impl;

import com.atguigu.spzx.manager.mapper.SysLogMapper;
import com.atguigu.spzx.manager.service.SysLogService;
import com.atguigu.spzx.model.entity.system.SysOperLog;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;


import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.TimeUnit;


@Service
public class SysLogServiceImpl implements SysLogService {
    private static final Logger logger = LoggerFactory.getLogger(SysLogService.class);  // 使用SLF4J日志框架
    private static final double LOCK_TIMEOUT_SECONDS = 0.1;
    private static final int OPER_LOG_LIST_TTL_MINUTES = 7;
    private static final int LOCK_TTL_SECONDS = 10;
    @Autowired
    private SysLogMapper sysLogMapper;
    @Autowired
    private RedisTemplate redisTemplate;
    @Override
    public PageInfo<SysOperLog> selectAllLogs(Integer pageNum, Integer pageSize) {
//        logger.info("pageNum:"+pageNum+"   pageSize:"+pageSize);
        List<SysOperLog> sysOperLogList;
        long startTime = System.currentTimeMillis();
        sysOperLogList = (List<SysOperLog>) redisTemplate.opsForValue().get("operLogList");
        if(sysOperLogList!=null){
            logger.info("selectAllLogs:" + sysOperLogList.size());
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            logger.info("redis代码运行时间： " + duration + " 毫秒");
            // 计算开始索引（基于0的索引）
            int startIndex = (pageNum - 1) * pageSize;
            // 计算结束索引（注意这里要检查是否越界）
            int endIndex = Math.min(startIndex + pageSize, sysOperLogList.size());
            // 构造PageInfo对象，传入实际的总记录数和当前页数据
            PageHelper.startPage(pageNum , pageSize);
            PageInfo pageInfo = new PageInfo(sysOperLogList.subList(startIndex, endIndex)) ;
            pageInfo.setTotal(sysOperLogList.size());
            pageInfo.setPages(sysOperLogList.size()/pageSize+1);
            pageInfo.setSize(pageSize);
            return pageInfo;
        }
        sysOperLogList = sysLogMapper.selectAllLogs();
        redisTemplate.opsForValue().set("operLogList", sysOperLogList,OPER_LOG_LIST_TTL_MINUTES, TimeUnit.MINUTES);
//        logger.info(String.valueOf(sysOperLogList.size()));
        PageHelper.startPage(pageNum , pageSize);
        startTime = System.currentTimeMillis();
        sysOperLogList = sysLogMapper.selectAllLogs();
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        logger.info("mysql代码运行时间： " + duration + " 毫秒");
        PageInfo pageInfo = new PageInfo(sysOperLogList) ;
        return pageInfo;

    }
}
