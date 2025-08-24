package com.atguigu.spzx.common.exception;

import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice//给Controller增加统一的操作与处理
public class GlobalExceptionHandler {
    //全局异常处理
    @ExceptionHandler(Exception.class)//捕获Controller执行中的异常并执行error()函数
    @ResponseBody//用于将java对象转换成JSON格式
    public Result error(){
        return Result.build(null, ResultCodeEnum.SYSTEM_ERROR);
    }
    @ExceptionHandler(GuiguException.class)
    @ResponseBody
    public Result error(GuiguException e){
        return Result.build(null,e.getResultCodeEnum());
    }
}
