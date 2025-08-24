package com.atguigu.spzx.manager.controller;

import com.atguigu.spzx.common.log.annotation.log;
import com.atguigu.spzx.manager.service.SysRoleService;
import com.atguigu.spzx.model.dto.system.SysRoleDto;
import com.atguigu.spzx.model.entity.system.SysRole;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/admin/system/sysRole")
public class SysRoleController {
    @Autowired
    private SysRoleService sysRoleService;

    //角色列表方法
    @PostMapping("/findByPage/{current}/{limit}")
    @log(title = "角色列表查询(分页)",businessType = 0)
    public Result finrByPage(@PathVariable("current") Integer current,
                             @PathVariable("limit") Integer limit,
                             @RequestBody SysRoleDto sysRoleDto){
        PageInfo<SysRole> pageInfo=sysRoleService.finrByPage(sysRoleDto,current,limit);
//        System.out.println(pageInfo.getPageSize());
        return Result.build(pageInfo, ResultCodeEnum.SUCCESS);
    }
    //查询所有角色
    @GetMapping("/findAllRole")
    public Result findAllRole(){
        List<SysRole> sysRoleList=sysRoleService.findAllRole();
        return Result.build(sysRoleList, ResultCodeEnum.SUCCESS);
    }
    //查询用户角色
    @PutMapping("/selectUserRole")
//    @log(title = "查询用户角色",businessType = 0)
    public Result selectUserRole(@RequestBody SysUser sysUser){
        List<SysRole> sysRoleList=sysRoleService.selectUserRole(sysUser);
        return Result.build(sysRoleList, ResultCodeEnum.SUCCESS);
    }
    //添加角色
    @PostMapping(value = "/saveSysRole")
    @log(title = "添加角色",businessType = 1)
    public Result saveSysRole(@RequestBody SysRole SysRole){
        sysRoleService.saveSysRole(SysRole);
        return Result.build(null,ResultCodeEnum.SUCCESS);
    }
    //修改角色
    @PutMapping(value = "/updateSysRole")
    @log(title = "修改角色",businessType = 2)
    public Result updateSysRole(@RequestBody SysRole sysRole) {
        sysRoleService.updateSysRole(sysRole) ;
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
    //删除角色
    @DeleteMapping(value = "/deleteById/{roleId}")
    @log(title = "删除角色",businessType = 3)
    public Result deleteById(@PathVariable(value = "roleId") Long roleId) {
        sysRoleService.deleteById(roleId) ;
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
    //查询所有角色
    @GetMapping(value = "/findAllRoles/{userId}")
    @log(title = "查询所有角色",businessType = 0)
    public Result findAllRoles(@PathVariable(value = "userId") Long userId) {
        Map<String, Object> resultMap = sysRoleService.findAllRoles(userId);
        return Result.build(resultMap , ResultCodeEnum.SUCCESS)  ;
    }
}
