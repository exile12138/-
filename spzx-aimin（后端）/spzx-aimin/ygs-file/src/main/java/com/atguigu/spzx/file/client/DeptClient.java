package com.atguigu.spzx.file.client;

import com.atguigu.spzx.model.entity.system.SysDept;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(value = "deptservice")
@Component
public interface DeptClient {
    @PostMapping(value = "/admin/dept/selectUserDept")
    Result<List<SysDept>> selectUserDept(@RequestBody SysUser sysUser);
}

