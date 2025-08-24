package com.atguigu.spzx.file.service.Impl;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.file.mapper.FileMapper;
import com.atguigu.spzx.file.mapper.FileShareMapper;
import com.atguigu.spzx.file.service.ShareFileService;
import com.atguigu.spzx.model.entity.system.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Service
public class ShareFileServiceImpl implements ShareFileService {
    @Autowired
    private RedisTemplate<String,Object> redisTemplate;
    @Autowired
    private RedisTemplate<String,String> redisTemplate2;
    @Autowired
    private FileShareMapper fileShareMapper;
//    @Autowired
//    private FileMapper fileMapper;
    @Override
    public boolean share_file(SysShareFile sysShareFile, String token) {
        String s=redisTemplate2.opsForValue().get("user:login"+token);
        SysUser sysUser= JSON.parseObject(s,SysUser.class);
//        sysShareFile.setOwner_name(Objects.requireNonNull(sysUser).getName());
        //获取分布式锁
        while(true){
            Boolean acquired = redisTemplate.opsForValue().setIfAbsent("ShareFileLLock", 1, 10, TimeUnit.SECONDS);
            if(acquired){
                break;
            }
        }
        List<SysShareFile> sysShareFileList= (List<SysShareFile>) redisTemplate.opsForValue().get("sysShareFileList");
        if(sysShareFileList==null){
            sysShareFileList=new ArrayList<>();
            sysShareFileList.add(sysShareFile);
            redisTemplate.opsForValue().set("sysShareFileList",sysShareFileList);
            //释放锁
            redisTemplate.delete("ShareFileLLock");
            return true;
        }else{
            sysShareFileList.add(sysShareFile);
            redisTemplate.opsForValue().set("sysShareFileList",sysShareFileList);
        }
        //释放锁
        redisTemplate.delete("ShareFileLLock");
        return false;

    }
    //查询所有共享文件
    @Override
    public List<SysShareFile> selectAllShareFiles() {
        return fileShareMapper.selectAll();
    }
    @Override
    public List<SysShareFile> selectMyShareFiles(String token) {
        System.out.println(token);
        String s=redisTemplate2.opsForValue().get("user:login"+token);
        SysUser sysUser= JSON.parseObject(s,SysUser.class);
        List<SysShareFile> result = new ArrayList<>();
        List<SysShareFile> shareFileList= (List<SysShareFile>) redisTemplate.opsForValue().get("sysShareFileList");
        System.out.println(shareFileList);
        if(shareFileList==null){
            return null;
        }
        for(SysShareFile sysShareFile:shareFileList){
            if(sysShareFile.getOwner_name().equals(sysUser.getName())){
                result.add(sysShareFile);
            }
        }
        return result;
    }

    @Override
    public List<SysShareFile> selectShareFile(String name,String token) {
        String s=redisTemplate2.opsForValue().get("user:login"+token);
        SysUser sysUser= JSON.parseObject(s,SysUser.class);
        List<SysShareFile> shareFileList= (List<SysShareFile>) redisTemplate.opsForValue().get("sysShareFileList");
        if(shareFileList==null){
            return null;
        }
        List<SysShareFile> result = new ArrayList<>();
        for(SysShareFile sysShareFile:shareFileList){
            if (sysShareFile.getOwner_name().equals(sysUser.getName())&&sysShareFile.getName().contains(name)) {
                result.add(sysShareFile);
            }
        }
        return result;
    }

    @Override
    public List<SysShareFile> selectUserCanGetFiles(SysUser sysUser1, List<SysRole> sysRoleList, List<SysDept> sysDeptList) {
        //获取分布式锁
        while(true){
            Boolean acquired = redisTemplate.opsForValue().setIfAbsent("ShareFileLLock", 1, 10, TimeUnit.SECONDS);
            if(acquired){
                break;
            }
        }
        List<SysShareFile> sysShareFileList= (List<SysShareFile>) redisTemplate.opsForValue().get("sysShareFileList");
        //释放锁
        redisTemplate.delete("ShareFileLLock");
        if(sysShareFileList==null){
            return null;
        }

        List<SysShareFile> result = new ArrayList<>();
        //待完成
        // 遍历共享文件列表
        for (SysShareFile shareFile : sysShareFileList) {
            // 检查owner_name是否等于sysUser1中的userName
            if (!shareFile.getOwner_name().equals(sysUser1.getUserName())) {
                // 用户的角色或部门是否出现在了SysShareFile中的dept或role
                if(shareFile.getRole().isEmpty()&&shareFile.getDept().isEmpty()){
                    result.add(shareFile);
                    continue;
                }
                boolean roleMatched =  isRoleMatched(shareFile, sysRoleList);
                boolean deptMatched =  isDeptMatched(shareFile, sysDeptList);

                if (roleMatched && deptMatched) {
                    System.out.println(shareFile);
                    result.add(shareFile);
                }
            }
        }
        return result;
    }


    @Override
    public void delete_file(SysShareFile sysShareFile) {
        while(true){
            Boolean acquired = redisTemplate.opsForValue().setIfAbsent("ShareFileLLock", 1, 10, TimeUnit.SECONDS);
            if(acquired){
                break;
            }
        }
        List<SysShareFile> sysShareFileList= (List<SysShareFile>) redisTemplate.opsForValue().get("sysShareFileList");
        if(sysShareFileList!=null){
            sysShareFileList.remove(sysShareFile);
            redisTemplate.opsForValue().set("sysShareFileList",sysShareFileList);
        }
        redisTemplate.delete("ShareFileLLock");
    }
    private boolean isRoleMatched(SysShareFile shareFile, List<SysRole> sysRoleList) {
        // 如果文件中的角色列表为空，则视为匹配
        if (shareFile.getRole().isEmpty()) {
            return true;
        }
        // 遍历用户的角色列表，如果任何一个角色匹配文件中的角色，则返回true
        for(SysRole sysRole:sysRoleList){
            if(shareFile.getRole().contains(sysRole.getRoleName())){
                return true;
            }
        }


        return false;
    }
    private boolean isDeptMatched(SysShareFile shareFile, List<SysDept> sysDeptList) {
        // 如果文件中的部门列表为空，则视为匹配
        if (shareFile.getDept().isEmpty()) {
            return true;
        }
        // 遍历用户的部门列表，如果任何一个部门匹配文件中的部门，则返回true
        for (SysDept sysDept : sysDeptList) {
            if(shareFile.getDept().contains(sysDept.getName())){
                return true;
            }
        }

        return false;
    }


}
