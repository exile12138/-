package com.atguigu.spzx.gateway;

import cn.hutool.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.concurrent.TimeUnit;
@Order(-1)
@Component
public class CustomGlobalFilter implements GlobalFilter {
    @Autowired
    private RedisTemplate<String,String> redisTemplate;
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        HttpHeaders headers = exchange.getRequest().getHeaders();
        HttpMethod requestMethod = exchange.getRequest().getMethod();
        String requestPath = exchange.getRequest().getURI().getPath();
//        System.out.println(exchange.getResponse());
        // 如果是OPTIONS请求或者指定的放行路径，直接放行
        if (HttpMethod.OPTIONS.equals(requestMethod) || isPathToBeSkipped(requestPath)) {
            return chain.filter(exchange);
        }
        String token = headers.getFirst("token");//获取token
        if (StrUtil.isEmpty(token)){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);//未登录
            return exchange.getResponse().setComplete();//为空拦截
        }
        //不为空，查询redis
        String S =  redisTemplate.opsForValue().get("user:login"+token);
        System.out.println("S:"+S);
        if (S==null){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);//未登录
            return exchange.getResponse().setComplete();//查不到拦截
        }
        //否则，更新redis过期时间
        redisTemplate.expire("user:login:" + token,30, TimeUnit.MINUTES);
       // 替换 headers 中的 token 值为用户名
        HttpHeaders modifiedHeaders = new HttpHeaders();
        modifiedHeaders.putAll(headers);
        modifiedHeaders.set("token", token);
        modifiedHeaders.set("sysUser",S);

        // 创建新的请求对象，并将修改后的 headers 应用到其中
        ServerHttpRequest modifiedRequest = exchange.getRequest().mutate().headers(httpHeaders -> httpHeaders.putAll(modifiedHeaders)).build();

        // 使用修改后的请求对象继续处理请求
        ServerWebExchange modifiedExchange = exchange.mutate().request(modifiedRequest).build();

        //放行
        return chain.filter(modifiedExchange);
    }

    private boolean isPathToBeSkipped(String requestPath) {
        return requestPath.startsWith("/admin/index/login") ||
                requestPath.startsWith("/admin/index/generateValidateCode");
        //||
//                requestPath.startsWith("/admin/file/admin/file/minio/downloadFile/test/testfolder/786e1f3ffc05de0c86cf91d0b84dfa27368912447.png");
    }

}
