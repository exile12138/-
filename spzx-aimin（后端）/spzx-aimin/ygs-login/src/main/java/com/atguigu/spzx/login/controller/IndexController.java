package com.atguigu.spzx.login.controller;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.common.log.annotation.log;
import com.atguigu.spzx.login.client.ManagerClient;
import com.atguigu.spzx.login.service.SysUserIndexService;
import com.atguigu.spzx.login.service.ValidateCodeService;
import com.atguigu.spzx.model.dto.system.LoginDto;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import com.atguigu.spzx.model.vo.system.LoginVo;
import com.atguigu.spzx.model.vo.system.ValidateCodeVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/index")
public class IndexController {
    @Autowired
    private SysUserIndexService sysUserIndexService;
    @Autowired
    private ValidateCodeService validateCodeService;
    @Autowired
    private ManagerClient managerClient;
    @Autowired
    private RedisTemplate<String,String> redisTemplate;
    //用户登录
    @PostMapping("/login")
    public Result login(@RequestBody LoginDto loginDto){
        System.out.println(loginDto);
        LoginVo loginVo=sysUserIndexService.login(loginDto);
        if(loginVo==null){
            return Result.build(null,ResultCodeEnum.DATA_ERROR);
        }
        return Result.build(loginVo, ResultCodeEnum.SUCCESS);
    }
    //前端生成验证码
    @GetMapping(value = "/generateValidateCode")
    public Result<ValidateCodeVo> generateValidateCode(){
//        System.out.println("generateValidateCode");
        ValidateCodeVo validateCodeVo=validateCodeService.generateValidateCode();
        return Result.build(validateCodeVo,ResultCodeEnum.SUCCESS);
    }
    //请求用户信息
    @GetMapping(value = "/getUserInfo")
    @log(title = "请求用户信息",businessType = 0)
    public Result getUserInfo(@RequestHeader(name = "token") String token,
                              @RequestHeader(name = "sysUser") String sysUser2){
        //根据token查询redis信息
//        System.out.println("token:"+token);
//        System.out.println("sysUser:"+sysUser2);
        SysUser sysUser=sysUserIndexService.getUserInfo(token);
        return Result.build(sysUser,ResultCodeEnum.SUCCESS);
    }
    //退出登录
    @GetMapping(value = "/logout")
    @log(title = "退出登录",businessType = 0)
    public Result logout(@RequestHeader(name = "token") String token){
        sysUserIndexService.logout(token);
        return Result.build(null,ResultCodeEnum.SUCCESS);
    }
    @PostMapping("/register")
    public Result register(@RequestBody SysUser sysUser){
        return Result.build(null,ResultCodeEnum.SUCCESS);
    }
    @PutMapping("/updateUserInfo")
    @log(title = "更改用户信息",businessType = 2)
    public Result updateUserInfo(@RequestBody SysUser sysUser,
                                 @RequestHeader(value = "token")String token){
        System.out.println("orign:"+sysUser);
        managerClient.updateSysUser(sysUser);
        sysUserIndexService.updateUserInfo(sysUser,token);
        return Result.build(null,ResultCodeEnum.SUCCESS);
    }
    @PutMapping("/getUserInfotest")
    public Result getUserInfotest(@RequestHeader(name = "token") String token){
//        System.out.println("token:"+token);
        String s=redisTemplate.opsForValue().get("user:login"+token);
        SysUser sysUser= JSON.parseObject(s,SysUser.class);
        return Result.build(sysUser,ResultCodeEnum.SUCCESS);
    }


}
