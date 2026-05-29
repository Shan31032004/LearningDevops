package com.Redis.learningRedis;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/otp")
public class OtpController {

    private final OTPService otpService;

    public OtpController(OTPService otpService) {
        this.otpService = otpService;
    }

    @GetMapping("/generate/{phoneNumber}")
    public ResponseEntity<String> generateOtp(@PathVariable String phoneNumber){
        String generate = otpService.generateOtp(phoneNumber);
        return ResponseEntity.ok(generate);
    }

    @GetMapping("/validate")
    public ResponseEntity<String> validate(@RequestParam String phoneNumber , @RequestParam String UserOtp){
        boolean isValid = otpService.validateOtp(phoneNumber , UserOtp);

        if(isValid){
            return ResponseEntity.ok("Otp is Verificed");
        }
        return ResponseEntity.ok("Incoreect OTP");
    }

}
