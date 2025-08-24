package com.atguigu.spzx.login.service;

import com.atguigu.spzx.model.vo.system.ValidateCodeVo;

public interface ValidateCodeService {
    ValidateCodeVo generateValidateCode();
}
