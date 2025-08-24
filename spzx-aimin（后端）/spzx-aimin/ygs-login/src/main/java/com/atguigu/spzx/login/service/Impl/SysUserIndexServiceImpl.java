package com.atguigu.spzx.login.service.Impl;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.common.exception.GuiguException;
import com.atguigu.spzx.login.mapper.SysUserMapper;
import com.atguigu.spzx.login.service.SysUserIndexService;
import com.atguigu.spzx.model.dto.system.LoginDto;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import com.atguigu.spzx.model.vo.system.LoginVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class SysUserIndexServiceImpl implements SysUserIndexService {
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private RedisTemplate<String,String> redisTemplate;
    @Autowired
    private RedisTemplate<String,Object> redisTemplate2;
    @Override
    public LoginVo login(LoginDto loginDto) {

        //获取输入验证码和存储到redis的key名称 loginDto获取到
        String captcha = loginDto.getCaptcha();
        String codeKey = loginDto.getCodeKey();
        //根据获取到的key查询reids
        String redisCode = (String) redisTemplate.opsForValue().get("user:validate" + codeKey);
        //比较输入验证码与redis中的验证码是否一致
        //isEmpty是否为空，equalsIgnoreCase忽略大小写比较
        if (StrUtil.isEmpty(redisCode)||!StrUtil.equalsIgnoreCase(captcha,redisCode)){
            return null;
        }

        //一致,删除redis中的验证码
        redisTemplate.delete("user:validate" + codeKey);
        //1获取提交过来的用户名
        String userName = loginDto.getUserName();

        //2.根据用户名查询数据表sys_user
        SysUser sysUser= sysUserMapper.selectUserInfoByUserName(userName);

        //3.查不到用户信息，用户不存在，返回错误信息
        if (sysUser==null){
//            throw new RuntimeException("用户名不存在");
            throw new GuiguException(ResultCodeEnum.LOGIN_ERROR);
        }

        //4.查询到用户信息，用户存在
        String database_password = sysUser.getPassword();
        String input_Password = loginDto.getPassword();
        input_Password = DigestUtils.md5DigestAsHex(input_Password.getBytes());

        //5.输入密码比较数据库密码是否一致
        if (!input_Password
                .equals(database_password)){
//            throw new RuntimeException("密码不正确");
            throw new GuiguException(ResultCodeEnum.LOGIN_ERROR);
        }
        //6.密码一致，登录成功；不一致，登录失败
        //7.登录成功,生产唯一标识token
        String token = UUID.randomUUID().toString().replaceAll("-","");
//        System.out.println(token);
        //8.把登录成功用户信息放入redis，设置redis的过期时间
        //key : token value : 用户信息
        redisTemplate.opsForValue().set("user:login"+token, JSON.toJSONString(sysUser), 7, TimeUnit.DAYS);

        //9.返回loginVo对象
        LoginVo loginVo = new LoginVo();
        loginVo.setToken(token);

        return loginVo;
//        return null;
    }
    //获取用户信息
    @Override
    public SysUser getUserInfo(String token) {
        //获取分布式锁
        while(true){
            Boolean acquired = redisTemplate2.opsForValue().setIfAbsent("changeUserInfo", 1, 10, TimeUnit.SECONDS);
            if(acquired){
                break;
            }
        }
        String s=redisTemplate.opsForValue().get("user:login"+token);
        redisTemplate2.delete("changeUserInfo");
        return JSON.parseObject(s,SysUser.class);
    }
    //退出登录
    @Override
    public void logout(String token) {
        redisTemplate.delete("user:login" + token);
    }

    @Override
    public void updateUserInfo(SysUser sysUser,String token) {
        //获取分布式锁
        while(true){
            Boolean acquired = redisTemplate2.opsForValue().setIfAbsent("changeUserInfo", 1, 10, TimeUnit.SECONDS);
            if(acquired){
                break;
            }
        }
        SysUser sysUser1= JSON.parseObject(redisTemplate.opsForValue().get("user:login"+token),SysUser.class);
        if (sysUser1==null){
            redisTemplate.opsForValue().set("user:login"+token,JSON.toJSONString(sysUser));
            return;
        }
        if (sysUser.getName() != null) {
            sysUser1.setName(sysUser.getName());
        }
        if(sysUser.getAvatar()!=null){
            sysUser1.setAvatar(sysUser.getAvatar());
        }
        if(sysUser.getDescription()!=null){
            sysUser1.setDescription(sysUser.getDescription());
        }
//        System.out.println("sysUser1:"+sysUser1);
        redisTemplate.delete("user:login"+token);
        redisTemplate.opsForValue().set("user:login"+token,JSON.toJSONString(sysUser1));
        redisTemplate2.delete("changeUserInfo");
    }
    //修改用户信息
}
