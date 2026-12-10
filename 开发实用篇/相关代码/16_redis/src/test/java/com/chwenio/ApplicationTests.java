package com.chwenio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

@SpringBootTest
class ApplicationTests {

    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    void set() {
        ValueOperations ops = redisTemplate.opsForValue();
        ops.set("key", "value");
    }

    @Test
    void get() {
        ValueOperations ops = redisTemplate.opsForValue();
        String key = (String) ops.get("key");
        System.out.println(key);
    }

    @Test
    void hset() {
        HashOperations ops = redisTemplate.opsForHash();
        ops.put("myhash","hashkey","hashvalue");
    }

    @Test
    void hget() {
        HashOperations ops = redisTemplate.opsForHash();
        String key = (String) ops.get("myhash","hashkey");
        System.out.println(key);
    }

}
