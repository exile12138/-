package com.atguigu.spzx.login.service;

import com.atguigu.spzx.model.dto.system.LoginDto;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.system.LoginVo;

public interface SysUserIndexService {
     LoginVo login(LoginDto loginDto);

     SysUser getUserInfo(String token);

     void logout(String token);

    void updateUserInfo(SysUser sysUser,String token);
}
