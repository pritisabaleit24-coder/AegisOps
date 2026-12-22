package com.shreyas.aegisops.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private ObjectMapper objectMapper;


    public void set(String key, Object value, long timeout) {

        redisTemplate.opsForValue().set(
                key,
                value,
                timeout,
                TimeUnit.MINUTES
        );
    }


    public Object get(String key) {

        return redisTemplate.opsForValue().get(key);
    }


    public void delete(String key) {

        redisTemplate.delete(key);
    }


    public <T> T get(
            String key,
            Class<T> clazz
    ) {

        Object value =
                redisTemplate.opsForValue().get(key);

        if (value == null) {
            return null;
        }

        return objectMapper.convertValue(
                value,
                clazz
        );
    }

    
}