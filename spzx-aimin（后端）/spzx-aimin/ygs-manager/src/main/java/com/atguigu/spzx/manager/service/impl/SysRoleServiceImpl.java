package com.atguigu.spzx.manager.service.impl;

import com.atguigu.spzx.manager.mapper.SysRoleMapper;
import com.atguigu.spzx.manager.service.SysRoleService;
import com.atguigu.spzx.model.dto.system.SysRoleDto;
import com.atguigu.spzx.model.entity.system.SysRole;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.tester.AutoConfigureGraphQlTester;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//角色管理
@Service
public class SysRoleServiceImpl implements SysRoleService {
    @Autowired
    private SysRoleMapper sysRoleMapper;

    @Override//角色列表查询并分页展示
    public PageInfo<SysRole> finrByPage(SysRoleDto sysRoleDto, Integer current, Integer limit) {
        //设置分页参数
        PageHelper.startPage(current,limit);
        //根据条件查询所有数据
        List<SysRole>list=sysRoleMapper.findByPage(sysRoleDto);
//        System.out.println(list.size()+"\n");
        PageInfo<SysRole> pageInfo = new PageInfo<>(list);
        return pageInfo;
    }

    @Override//添加角色
    public void saveSysRole(SysRole sysRole) {
        sysRoleMapper.saveSysRole(sysRole);
    }

    @Override//修改角色
    public void updateSysRole(SysRole sysRole) {
        sysRoleMapper.updateSysRole(sysRole);
    }

    @Override//删除角色
    public void deleteById(Long roleId) {
        sysRoleMapper.deleteById(roleId);
    }

    @Override//查询所有角色
    public Map<String, Object> findAllRoles(Long userId) {
        // 查询所有的角色数据
        List<SysRole> sysRoleList = sysRoleMapper.findAllRoles() ;
        // 查询当前登录用户的角色数据
        List<Long> sysRoles = sysRoleMapper.findSysUserRoleByUserId(userId);
        Map<String , Object> resultMap = new HashMap<>() ;
        resultMap.put("allRolesList" , sysRoleList) ;
        resultMap.put("sysUserRoles", sysRoles);
        return resultMap;
    }
    //查询用户角色
    @Override
    public List<SysRole> selectUserRole(SysUser sysUser) {
        List<SysRole> sysRoleList = sysRoleMapper.selectUserRole(sysUser);
        return sysRoleList;
    }

    @Override
    public List<SysRole> findAllRole() {
        return sysRoleMapper.findAllRoles();
    }
}
