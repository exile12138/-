package com.atguigu.spzx.manager.service.impl;

import com.atguigu.spzx.common.log.service.AsyncOperLogService;
import com.atguigu.spzx.manager.mapper.SysLogMapper;
import com.atguigu.spzx.model.entity.system.SysOperLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class AsyncOperLogServiceImpl implements AsyncOperLogService {
    private static final int LOCK_TTL_SECONDS = 10;
    private static final int OPER_LOG_LIST_TTL_MINUTES = 7;
    @Autowired
    private SysLogMapper sysLogMapper;
    @Autowired
    private RedisTemplate redisTemplate;
    @Override
    public void saveSysOperLog(SysOperLog sysOperLog) {
        sysOperLog.setCreateTime(new Date());
        while(true){
            Boolean acquired = redisTemplate.opsForValue().setIfAbsent("WirteLock", 1, LOCK_TTL_SECONDS, TimeUnit.SECONDS);
            if(acquired){
                break;
            }
        }

        List<SysOperLog> sysOperLogList= (List<SysOperLog>) redisTemplate.opsForValue().get("operLogList");
        if(sysOperLogList!=null){
            System.out.println(sysOperLogList.size());
            sysOperLogList.add(0,sysOperLog);
            redisTemplate.opsForValue().set("operLogList", sysOperLogList,OPER_LOG_LIST_TTL_MINUTES, TimeUnit.MINUTES);
            System.out.println(sysOperLogList.size());
        }
        redisTemplate.delete("WirteLock");
        sysLogMapper.insert(sysOperLog);
    }
}
