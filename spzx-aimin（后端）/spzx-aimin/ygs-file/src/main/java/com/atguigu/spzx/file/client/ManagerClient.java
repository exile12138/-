package com.atguigu.spzx.file.client;

import com.atguigu.spzx.model.entity.system.SysRole;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(value = "managerservice")
@Component
public interface ManagerClient {
    @PutMapping(value = "/admin/system/sysRole/selectUserRole")
    Result<List<SysRole>> selectUserRole(@RequestBody SysUser sysUser);

}
