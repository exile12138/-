//package com.atguigu.spzx.manager.interceptor;
//
//import cn.hutool.core.util.StrUtil;
//import com.alibaba.fastjson.JSON;
//import com.atguigu.spzx.model.entity.system.SysUser;
//import com.atguigu.spzx.model.vo.common.Result;
//import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
//import com.atguigu.spzx.utils.AuthContextUtil;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.lang.Nullable;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.concurrent.TimeUnit;
//
//@Component
//public class LoginAuthInterceptor implements HandlerInterceptor {
//    @Autowired
//    private RedisTemplate<String,String> redisTemplate;
//    @Override
//    //在方法之前执行
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        //1获取请求方式
//        //options预检请求直接放行
//        String method = request.getMethod();
//        if ("OPTIONS".equals(method)){
//            return true;
//        }
//        //2从请求头中获取token
//        String token = request.getHeader("token");
////        System.out.println(token+"\n");
//        //为空返回错误
//        if (StrUtil.isEmpty(token)){
//            responseNoLoginInfo(response);
//            return false;
//        }
//        //不为空，查询redis
//        String s = redisTemplate.opsForValue().get("user:login"+token);
////        System.out.println(s+"\n");
//        if (StrUtil.isEmpty(s)){
//            responseNoLoginInfo(response);
//            return false;
//        }
//        //redis查到用户信息，将其放入ThreadLocal中
//        AuthContextUtil.set(JSON.parseObject(s,SysUser.class));
//        //更新redis过期时间
//        redisTemplate.expire("user:login:" + token,30, TimeUnit.MINUTES);
//        //放行
//        return true;
//    }
//    @Override
//    //所有操作完成之后执行
//    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
//        AuthContextUtil.remove();
//    }
//    private void responseNoLoginInfo(HttpServletResponse response) {
//        Result<Object> result = Result.build(null, ResultCodeEnum.LOGIN_AUTH);
//        PrintWriter writer = null;
//        response.setCharacterEncoding("UTF-8");
//        response.setContentType("text/html; charset=utf-8");
//        try {
//            writer = response.getWriter();
//            writer.print(JSON.toJSONString(result));
//        } catch (IOException e) {
//            e.printStackTrace();
//        } finally {
//            if (writer != null) writer.close();
//        }
//    }
//}
