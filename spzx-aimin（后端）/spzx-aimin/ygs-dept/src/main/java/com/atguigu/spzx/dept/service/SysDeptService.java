package com.atguigu.spzx.dept.service;

import com.atguigu.spzx.model.entity.system.SysDept;
import com.atguigu.spzx.model.entity.system.SysMenu;
import com.atguigu.spzx.model.entity.system.SysUser;

import java.util.List;

public interface SysDeptService {

    List<SysDept> findNodes();

    void save(SysDept sysDept);

    void updateById(SysDept sysDept);

    void removeById(Long id);

    List<SysDept> findALLMainDepts();

    List<SysDept> selectUserDept(SysUser sysUser);

    void saveDeptForUser(SysDept sysDept, String token);
}
