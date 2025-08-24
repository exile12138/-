package com.atguigu.spzx.dept.controller;

import com.atguigu.spzx.common.log.annotation.log;
import com.atguigu.spzx.dept.service.SysDeptService;
import com.atguigu.spzx.model.entity.system.SysDept;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/admin/dept")
public class SysDeptController {
    @Autowired
    private SysDeptService sysDeptService;
    //查询所有部门
    @GetMapping("/findNodes")
    @log(title = "查询所有部门",businessType = 0)
    public Result findNodes() {
        List<SysDept> list = sysDeptService.findNodes();
        return Result.build(list , ResultCodeEnum.SUCCESS) ;
    }
    //查询所有主部门
    @GetMapping("/findALLMainDepts")
    @log(title = "主部门查询",businessType = 0)
    public Result findALLMainDepts() {
        List<SysDept> list = sysDeptService.findALLMainDepts();
        return Result.build(list, ResultCodeEnum.SUCCESS) ;
    }
    //查询用户所属的部门
    @PostMapping("/selectUserDept")
    public Result selectUserDept(@RequestBody SysUser sysUser) {
        List<SysDept> sysDeptList=sysDeptService.selectUserDept(sysUser);
        return Result.build(sysDeptList, ResultCodeEnum.SUCCESS) ;
    }

    //添加部门
    @PostMapping("/save")
    @log(title = "添加部门",businessType = 1)
    public Result save(@RequestBody SysDept sysDept){
//        System.out.println(sysDept.getName());
        sysDeptService.save(sysDept);
        return Result.build(null,ResultCodeEnum.SUCCESS);
    }
    //修改部门
    @PutMapping("/updateById")
    @log(title = "修改部门",businessType = 2)
    public Result updateById(@RequestBody SysDept sysDept) {
        sysDeptService.updateById(sysDept);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
    //删除部门
    @DeleteMapping("/removeById/{id}")
    @log(title = "删除部门",businessType = 3)
    public Result removeById(@PathVariable Long id) {
        sysDeptService.removeById(id);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
    @PostMapping("/saveDeptForUser")
    public Result saveDeptForUser(@RequestBody SysDept sysDept,
                                  @RequestHeader(value = "token")String token) {
        sysDeptService.saveDeptForUser(sysDept,token);
        return Result.build(null,ResultCodeEnum.SUCCESS) ;
    }
}
