package com.atguigu.spzx.menu.service;

import com.atguigu.spzx.model.entity.system.SysMenu;

import java.util.List;

public interface MenuService {
    List<SysMenu> findNodes();

    void save(SysMenu sysMenu);

    void updateById(SysMenu sysMenu);

    void removeById(Long id);
}
