package com.atguigu.spzx.file.service;

import com.atguigu.spzx.model.entity.system.*;

import java.util.List;

public interface ShareFileService {
    boolean share_file(SysShareFile sysShareFile, String token);

    List<SysShareFile> selectAllShareFiles();
    

    void delete_file(SysShareFile sysShareFile);

    List<SysShareFile> selectMyShareFiles(String token);

    List<SysShareFile> selectShareFile(String name,String token);

    List<SysShareFile> selectUserCanGetFiles(SysUser sysUser1, List<SysRole> sysRoleList, List<SysDept> sysDeptList);
}
