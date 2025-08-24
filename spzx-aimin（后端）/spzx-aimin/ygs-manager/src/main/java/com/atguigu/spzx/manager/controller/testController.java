package com.atguigu.spzx.manager.controller;

import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class testController {
    @GetMapping("/{one}")
    public Result re(@PathVariable("one") Integer one){
        Integer x =one;
        return Result.build(x,ResultCodeEnum.SUCCESS);
    }
}
