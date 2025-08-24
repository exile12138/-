package com.atguigu.spzx.file.controller;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.file.client.DeptClient;
import com.atguigu.spzx.file.client.ManagerClient;
import com.atguigu.spzx.file.service.ShareFileService;
import com.atguigu.spzx.model.entity.system.SysDept;
import com.atguigu.spzx.model.entity.system.SysRole;
import com.atguigu.spzx.model.entity.system.SysShareFile;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/file/minio")
public class ShareFileController {

    @Autowired
    private ShareFileService shareFileService;
    @Autowired
    private RedisTemplate<String,Object> redisTemplate;
    @Autowired
    private ManagerClient managerClient;
    @Autowired
    private DeptClient deptClient;
    //分享文件
    @PostMapping("/shareFile")
    public Result shareFile(@RequestBody SysShareFile sysShareFile,
                            @RequestHeader(name = "token") String token){
        //权限校验
        System.out.println(sysShareFile);
        check_sysShareFile(sysShareFile);
//        SysUser sysUser= JSON.parseObject(token,SysUser.class);
        shareFileService.share_file(sysShareFile,token);
        return Result.build(null,ResultCodeEnum.SUCCESS);
    }
    @PutMapping("/selectMyShareFiles")
    public Result selectMyShareFiles(@RequestHeader(value = "token") String token){
//        SysUser sysUser= JSON.parseObject(token,SysUser.class);
        List<SysShareFile> sysShareFileList=shareFileService.selectMyShareFiles(token);
        return Result.build(sysShareFileList,ResultCodeEnum.SUCCESS);
    }
    @PutMapping("/selectUserCanGetFiles")
    public Result selectUserCanGetFiles(@RequestHeader(value = "sysUser") String sysUser){
        SysUser sysUser1= JSON.parseObject(sysUser,SysUser.class);
        List<SysRole> sysRoleList= managerClient.selectUserRole(sysUser1).getData();
        List<SysDept> sysDeptList= deptClient.selectUserDept(sysUser1).getData();
        List<SysShareFile> sysShareFileList=shareFileService.selectUserCanGetFiles(sysUser1,sysRoleList,sysDeptList);
        return Result.build(sysShareFileList,ResultCodeEnum.SUCCESS);
    }
    @PutMapping("/selectShareFile")
    public Result selectShareFile(@RequestBody SysShareFile sysShareFile,
                                  @RequestHeader(value = "token") String token){
        System.out.println(sysShareFile.getName());
//        SysUser sysUser= JSON.parseObject(token,SysUser.class);
        List<SysShareFile>sysShareFileList=shareFileService.selectShareFile(sysShareFile.getName(),token);
        return Result.build(sysShareFileList,ResultCodeEnum.SUCCESS);
    }

    @PutMapping("/deleteFile")
    public Result deleteFile(@RequestBody SysShareFile sysShareFile){
        shareFileService.delete_file(sysShareFile);
        return Result.build(null,ResultCodeEnum.SUCCESS);
    }
    @GetMapping("/selectAllShareFiles")
    public Result selectAllShareFiles(){
        List<SysShareFile> SysShareFileList=shareFileService.selectAllShareFiles();
        return Result.build(SysShareFileList,ResultCodeEnum.SUCCESS);
    }
    @GetMapping("/testFind")
    public Result testFind(){
        System.out.println(redisTemplate.opsForValue().get("sysShareFileList"));
        List<SysShareFile> sysShareFileList= (List<SysShareFile>) redisTemplate.opsForValue().get("sysShareFileList");
        return Result.build(sysShareFileList,ResultCodeEnum.SUCCESS);
    }
    @DeleteMapping("/deleteFind")
    public Result deleteFind(){
        redisTemplate.delete("sysShareFileList");
        return Result.build(null,ResultCodeEnum.SUCCESS);
    }
    private void check_sysShareFile(SysShareFile sysShareFile){
        if(sysShareFile.getDuration_day()<=0){
            sysShareFile.setDuration_day(Integer.MAX_VALUE);
        }

        if(Integer.parseInt(sysShareFile.getMax_times())<=0){
            sysShareFile.setMax_times("2147483647");
        }
    }

}
