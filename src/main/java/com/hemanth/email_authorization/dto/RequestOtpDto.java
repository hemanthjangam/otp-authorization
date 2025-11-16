package com.hemanth.email_authorization.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RequestOtpDto {
    @NotBlank
    @Email
    private String email;

    public RequestOtpDto() {}
    public RequestOtpDto(String email) { this.email = email; }
}

