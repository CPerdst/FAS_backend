package com.l1akr.fasauth.configuration;

import com.l1akr.fas_common.util.JwtProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class JwtConfiguration {

    @Value("${jwt.secret:jwt-secret-123456}")
    private String secret; // 签名秘钥

    @Value("${jwt.expire:604800000}") // 默认7天过期时间
    private long expire; // 过期时长

    @Bean
    public JwtProvider jwtProvider() {
        return new JwtProvider(secret, expire);
    }

}
