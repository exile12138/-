package com.atguigu.spzx.manager.controller;

import com.atguigu.spzx.manager.service.SysLogService;
import com.atguigu.spzx.model.entity.system.SysOperLog;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/system/sysLog")
public class SysLogController {
    @Autowired
    private SysLogService sysLogService;
    @Autowired
    private RedisTemplate redisTemplate;
    @GetMapping("/selectAllLogs/{pageNum}/{pageSize}")
    public Result selectAllLogs(@PathVariable(value = "pageNum") Integer pageNum ,
                                @PathVariable(value = "pageSize") Integer pageSize) {
//        System.out.println(pageNum+"+"+pageSize);
        PageInfo<SysOperLog> sysOperLogList=sysLogService.selectAllLogs(pageNum,pageSize);
        System.out.println(sysOperLogList);
        return Result.build(sysOperLogList, ResultCodeEnum.SUCCESS);
    }
    @DeleteMapping("/deleteRedisLog")
    public Result deleteRedisLog() {
        redisTemplate.delete("operLogList");
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
