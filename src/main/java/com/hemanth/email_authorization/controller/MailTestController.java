package com.hemanth.email_authorization.controller;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailTestController {

    private final JavaMailSender mailSender;

    public MailTestController(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @GetMapping("/test-email")
    public String testEmail() {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo("hemanthjangam.edu@gmail.com"); // send to yourself
            msg.setSubject("Test SMTP from Spring Boot");
            msg.setText("If you see this, SMTP via Gmail works.");

            mailSender.send(msg);
            return "Email send attempt completed. Check logs + inbox/spam.";
        } catch (Exception e) {
            // log full exception
            e.printStackTrace();
            return "Email send failed: " + e.getClass().getSimpleName() + " - " + e.getMessage();
        }
    }
}
