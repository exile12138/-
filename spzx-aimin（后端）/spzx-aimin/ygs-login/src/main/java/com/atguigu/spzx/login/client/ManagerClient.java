package com.atguigu.spzx.login.client;

import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "managerservice")
@Component
public interface ManagerClient {
    @PutMapping("/admin/system/sysUser/updateSysUser")
    Result updateSysUser(@RequestBody SysUser sysUser);
}
