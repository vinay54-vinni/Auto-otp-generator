package com.example.otpapp.controller;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.otpapp.model.OtpResponse;
import com.example.otpapp.service.OtpService;

@RestController
@RequestMapping("/api/otp")
@CrossOrigin(origins = "*")
public class OtpController {

    private final OtpService otpService;

    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    @GetMapping("/generate")
    public OtpResponse generateOtp(@RequestParam int digits) {

        String otp = otpService.generateOtp(digits);

        LocalDateTime expiry = LocalDateTime.now().plusSeconds(30);

        return new OtpResponse(otp, expiry);
    }
}