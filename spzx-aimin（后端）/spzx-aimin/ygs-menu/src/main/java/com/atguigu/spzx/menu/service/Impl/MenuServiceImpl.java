package com.atguigu.spzx.menu.service.Impl;

import com.atguigu.spzx.common.exception.GuiguException;
import com.atguigu.spzx.menu.mapper.MenuMapper;
import com.atguigu.spzx.menu.service.MenuService;
import com.atguigu.spzx.menu.tool.MenuHelper;
import com.atguigu.spzx.model.entity.system.SysMenu;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuServiceImpl implements MenuService {
    @Autowired
    private MenuMapper menuMapper;
    @Override
    public List<SysMenu> findNodes() {
        List<SysMenu> sysMenuList = menuMapper.selectAll() ;
        if (CollectionUtils.isEmpty(sysMenuList)) return null;
        List<SysMenu> treeList = MenuHelper.buildTree(sysMenuList); //构建树形数据
        return treeList;
    }

    @Override
    public void save(SysMenu sysMenu) {
        menuMapper.insert(sysMenu) ;
    }

    @Override
    public void updateById(SysMenu sysMenu) {
        menuMapper.updateById(sysMenu) ;
    }

    @Override
    public void removeById(Long id) {
        int count = menuMapper.countByParentId(id);  // 先查询是否存在子菜单，如果存在不允许进行删除
        if (count > 0) {
            throw new GuiguException(ResultCodeEnum.NODE_ERROR);
        }
        menuMapper.deleteById(id);		// 不存在子菜单直接删
    }
}
