package com.example.otpapp.model;

import java.time.LocalDateTime;

public class OtpResponse {

    private String otp;
    private LocalDateTime expiry;

    public OtpResponse(String otp, LocalDateTime expiry) {
        this.otp = otp;
        this.expiry = expiry;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    public void setExpiry(LocalDateTime expiry) {
        this.expiry = expiry;
    }
}