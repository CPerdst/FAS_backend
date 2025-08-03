package com.l1akr.fasauth.configuration;

import com.l1akr.fas_common.serializer.GsonRedisSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfiguration {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);

        // key 使用字符串序列化器
        template.setKeySerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());

        // value 使用 Gson 序列化器
        template.setValueSerializer(new GsonRedisSerializer<>(Object.class));
        template.setHashValueSerializer(new GsonRedisSerializer<>(Object.class));

        template.afterPropertiesSet();
        return template;
    }

}
