package com.hemanth.email_authorization.controller;

import com.hemanth.email_authorization.dto.RequestOtpDto;
import com.hemanth.email_authorization.dto.VerifyOtpDto;
import com.hemanth.email_authorization.service.OtpService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final OtpService otpService;

    public AuthController(OtpService otpService) {
        this.otpService = otpService;
    }

    @PostMapping("/request-otp")
    public ResponseEntity<?> requestOtp(@Valid @RequestBody RequestOtpDto request) {
        try {
            otpService.createAndSendOtp(request.getEmail());
            return ResponseEntity.ok().body("OTP sent to email if it exists (check inbox/spam).");
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Failed to send OTP: " + ex.getMessage());
        }
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@Valid @RequestBody VerifyOtpDto request) {
        boolean ok = otpService.verifyOtp(request.getEmail(), request.getOtp());
        if (ok) {
            return ResponseEntity.ok().body("OTP verified. Login successful.");
        } else {
            return ResponseEntity.status(400).body("Invalid or expired OTP.");
        }
    }
}

