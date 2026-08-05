package com.example.otpapp.service;

import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class OtpService {

    public String generateOtp(int digits) {
        Random random = new Random();

        int min = (int) Math.pow(10, digits - 1);
        int max = (int) Math.pow(10, digits) - 1;

        int otp = random.nextInt(max - min + 1) + min;

        return String.valueOf(otp);
    }
}