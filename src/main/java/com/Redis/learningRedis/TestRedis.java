package com.Redis.learningRedis;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class TestRedis {
    @Autowired
    private RedisTemplate<String , Object>redisTemplate;

    @PostConstruct
    public void testRedis() {
        redisTemplate.opsForValue().set("name", "Sushant");
        redisTemplate.opsForHash().put("user", "name","Sushant");
        redisTemplate.opsForList().leftPush("Chat","this is shan");
        redisTemplate.opsForList().rightPush("Chat","Hey");
        System.out.println(redisTemplate.opsForValue().get("name"));
        System.out.println(redisTemplate.opsForHash().get("user","name"));
        System.out.println(redisTemplate.opsForList().index("Chat",1));


    }



    
}
