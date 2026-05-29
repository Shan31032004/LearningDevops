package com.Redis.learningRedis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Random;

@Service
public class OTPService {

    @Autowired
    private RedisTemplate<String , Object> redisTemplate;

    public String generateOtp(String phoneNumber){

        Random rand = new Random();
        int otp = 1000 + rand.nextInt(9000);

        String key = "otp" + phoneNumber;

        //store otp in redis
        redisTemplate.opsForValue().set(key , String.valueOf(otp), Duration.ofSeconds(120));

        return String.valueOf(otp);

    }

    public boolean validateOtp(String phoneNumber , String UserOtp){

        String key = "otp"+phoneNumber;

        Object storedOtp = redisTemplate.opsForValue().get(key);
        if(storedOtp==null){
            return false;
        }
        if(storedOtp.toString().equals(UserOtp)){
            redisTemplate.delete(key);
            return true;
        }
        return false;

    }


}
