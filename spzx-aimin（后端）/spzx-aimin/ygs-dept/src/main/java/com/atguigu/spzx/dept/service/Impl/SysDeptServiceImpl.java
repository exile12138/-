package com.atguigu.spzx.dept.service.Impl;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.common.exception.GuiguException;
import com.atguigu.spzx.dept.mapper.SysDeptMapper;
import com.atguigu.spzx.dept.service.SysDeptService;
import com.atguigu.spzx.dept.tool.DeptHelper;
import com.atguigu.spzx.model.entity.system.SysDept;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import java.util.List;

@Service
public class SysDeptServiceImpl implements SysDeptService {
    @Autowired
    private SysDeptMapper sysDeptMapper;
    @Autowired
    private RedisTemplate<String,String> redisTemplate;
    @Override//查询所有部门
    public List<SysDept> findNodes() {
        List<SysDept> sysDeptList=sysDeptMapper.selectAll();
        if (CollectionUtils.isEmpty(sysDeptList))return null;
        List<SysDept> treeList= DeptHelper.buildTree(sysDeptList);
        return treeList;
    }
    @Override//查询所有主部门
    public List<SysDept> findALLMainDepts() {
        return sysDeptMapper.selectAllMainDepts();
    }

    @Override
    public List<SysDept> selectUserDept(SysUser sysUser) {
        return sysDeptMapper.selectUserDept(sysUser);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveDeptForUser(SysDept sysDept, String token) {
        SysUser sysUser= JSON.parseObject(redisTemplate.opsForValue().get("user:login"+token),SysUser.class);
        sysDeptMapper.deleteUserDept(sysUser);
        sysDeptMapper.saveDeptForUser(sysUser,sysDept);
    }

    @Override//添加部门
    public void save(SysDept sysDept) {
        sysDeptMapper.insert(sysDept);
    }

    @Override//修改部门
    public void updateById(SysDept sysDept) {
        sysDeptMapper.updateById(sysDept);
    }

    @Override//删除部门
    public void removeById(Long id) {
        int count=sysDeptMapper.countByParentId(id);
        if (count>0){
            throw new GuiguException(ResultCodeEnum.NODE_ERROR);
        }
        sysDeptMapper.deleteById(id);
    }



}
