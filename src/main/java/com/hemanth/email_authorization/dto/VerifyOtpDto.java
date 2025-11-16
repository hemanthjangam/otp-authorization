package com.hemanth.email_authorization.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class VerifyOtpDto {
    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Pattern(regexp = "\\d{4,8}", message = "OTP must be numeric")
    private String otp;

    public VerifyOtpDto() {}
    public VerifyOtpDto(String email, String otp) { this.email = email; this.otp = otp; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getOtp() { return otp; }
    public void setOtp(String otp) { this.otp = otp; }
}

