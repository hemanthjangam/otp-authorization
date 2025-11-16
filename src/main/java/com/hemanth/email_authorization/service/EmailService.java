package com.hemanth.email_authorization.service;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.from:no-reply@example.com}")
    private String fromAddress;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOtpEmail(String to, String otp, int expiryMinutes) {
        String subject = "Your OTP code";
        String text = buildOtpText(otp, expiryMinutes, to);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);

        mailSender.send(message);
    }

    private String buildOtpText(String otp, int expiryMinutes, String to) {
        return "Hello,\n\n" +
                "Your OTP for login is: " + otp + "\n\n" +
                "This code will expire in " + expiryMinutes + " minutes.\n\n" +
                "If you did not request this, please ignore.\n\n" +
                "Thanks,\nYour App";
    }
}
