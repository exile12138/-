package com.atguigu.spzx.menu.service;

import com.atguigu.spzx.model.dto.system.AssginMenuDto;
import com.atguigu.spzx.model.vo.system.SysMenuVo;

import java.util.List;
import java.util.Map;

public interface SysRoleMenuService {
    Map<String, Object> findSysRoleMenuByRoleId(Long roleId);

    void doAssign(AssginMenuDto assginMenuDto);

    List<SysMenuVo> findUserMenuList(String token);
}
