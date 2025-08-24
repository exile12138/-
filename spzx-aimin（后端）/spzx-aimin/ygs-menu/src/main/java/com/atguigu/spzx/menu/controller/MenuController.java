package com.atguigu.spzx.menu.controller;

import com.atguigu.spzx.menu.service.MenuService;
import com.atguigu.spzx.model.entity.system.SysMenu;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/menu")
public class MenuController {
    @Autowired
    private MenuService menuService;
    //查询所有菜单 /admin/menu/findNodes
    @GetMapping("/findNodes")
    public Result findNodes() {
        List<SysMenu> list = menuService.findNodes();
        return Result.build(list , ResultCodeEnum.SUCCESS) ;
    }
    //添加菜单
    @PostMapping("/save")
    public Result save(@RequestBody SysMenu sysMenu) {
        menuService.save(sysMenu);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
    //修改菜单
    @PutMapping("/updateById")
    public Result updateById(@RequestBody SysMenu sysMenu) {
        menuService.updateById(sysMenu);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
    //删除菜单
    @DeleteMapping("/removeById/{id}")
    public Result removeById(@PathVariable Long id) {
        menuService.removeById(id);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
}
