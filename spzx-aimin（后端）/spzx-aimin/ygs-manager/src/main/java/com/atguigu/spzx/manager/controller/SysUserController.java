package com.atguigu.spzx.manager.controller;

import com.atguigu.spzx.common.log.annotation.log;
import com.atguigu.spzx.manager.service.SysUserService;
import com.atguigu.spzx.model.dto.system.SysUserDto;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/admin/system/sysUser")
public class SysUserController {
    @Autowired
    private SysUserService sysUserService;
    //用户数据列表
    @GetMapping(value = "/findByPage/{pageNum}/{pageSize}")
    @log(title = "查询用户数据列表",businessType = 0)
    public Result findByPage(SysUserDto sysUserDto ,
                             @PathVariable(value = "pageNum") Integer pageNum ,
                             @PathVariable(value = "pageSize") Integer pageSize) {
        PageInfo<SysUser> pageInfo = sysUserService.FindByPage(sysUserDto , pageNum , pageSize) ;
        return Result.build(pageInfo , ResultCodeEnum.SUCCESS) ;
    }
    //添加用户
    @PostMapping(value = "/saveSysUser")
    @log(title = "添加用户",businessType = 1)
    public Result saveSysUser(@RequestBody SysUser sysUser) {
        sysUserService.saveSysUser(sysUser) ;
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
    //修改用户
    @PutMapping(value = "/updateSysUser")
    @log(title = "修改用户",businessType = 2)
    public Result updateSysUser(@RequestBody SysUser sysUser) {
        System.out.println(sysUser);
        sysUserService.updateSysUser(sysUser);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }

    //删除用户
    @DeleteMapping(value = "/deleteById/{userId}")
    @log(title = "删除用户",businessType = 3)
    public Result deleteById(@PathVariable(value = "userId") Long userId) {
        sysUserService.deleteById(userId) ;
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
}
