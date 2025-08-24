package com.atguigu.spzx.common.log.aspect;

import com.atguigu.spzx.common.log.annotation.log;
import com.atguigu.spzx.common.log.service.AsyncOperLogService;
import com.atguigu.spzx.common.log.utils.LogUtil;
import com.atguigu.spzx.model.entity.system.SysOperLog;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {
    @Autowired
    private AsyncOperLogService asyncOperLogService;
    //环绕通知
    @Around(value = "@annotation(sysLog)")
    public Object doAroundAdvice(ProceedingJoinPoint joinPoint, log sysLog)  {
        SysOperLog sysOperLog=new SysOperLog();
        LogUtil.beforeHandleLog(sysLog,joinPoint,sysOperLog);

        //执行业务方法
        Object proceed=null;
        try {
            proceed=joinPoint.proceed();
            LogUtil.afterHandlLog(sysLog,proceed,sysOperLog,0,null);
        }catch (Throwable e){
            e.printStackTrace();
            LogUtil.afterHandlLog(sysLog,proceed,sysOperLog,1,e.getMessage());
            throw new RuntimeException();
        }
        asyncOperLogService.saveSysOperLog(sysOperLog);
        return proceed;
    }

}
