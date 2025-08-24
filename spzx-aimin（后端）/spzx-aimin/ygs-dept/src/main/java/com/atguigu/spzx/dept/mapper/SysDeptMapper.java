package com.atguigu.spzx.dept.mapper;

import com.atguigu.spzx.model.entity.system.SysDept;
import com.atguigu.spzx.model.entity.system.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysDeptMapper {
    List<SysDept> selectAll();

    void insert(SysDept sysDept);

    void updateById(SysDept sysDept);

    int countByParentId(Long id);

    void deleteById(Long id);

    List<SysDept> selectAllMainDepts();

    List<SysDept> selectUserDept(SysUser sysUser);

    void deleteUserDept(SysUser sysUser);

    void saveDeptForUser(@Param("user") SysUser sysUser, @Param("dept") SysDept sysDept);
}
