package com.hemanth.email_authorization.service;


import com.hemanth.email_authorization.entity.OtpToken;
import com.hemanth.email_authorization.repository.OtpTokenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class OtpService {
    private final OtpTokenRepository otpRepo;
    private final EmailService emailService;
    private final Random random = new Random();

    private final int otpLength;
    private final int expiryMinutes;

    public OtpService(OtpTokenRepository otpRepo,
                      EmailService emailService,
                      @Value("${app.otp.length:6}") int otpLength,
                      @Value("${app.otp.expiration-minutes:5}") int expiryMinutes) {
        this.otpRepo = otpRepo;
        this.emailService = emailService;
        this.otpLength = otpLength;
        this.expiryMinutes = expiryMinutes;
    }

    public String generateNumericOtp() {
        // generate OTP with leading zeros if needed
        int max = (int) Math.pow(10, otpLength);
        int otpInt = random.nextInt(max - (max/10)) + (max/10);
        String otp = String.valueOf(otpInt);
        if (otp.length() > otpLength) {
            otp = otp.substring(0, otpLength);
        } else if (otp.length() < otpLength) {
            otp = String.format("%0" + otpLength + "d", otpInt);
        }
        return otp;
    }

    @Transactional
    public void createAndSendOtp(String email) {
        otpRepo.deleteAllByEmail(email);

        String otp = generateNumericOtp();
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(expiryMinutes);

        OtpToken token = new OtpToken(email, otp, expiresAt);
        otpRepo.save(token);

        emailService.sendOtpEmail(email, otp, expiryMinutes);
    }

    @Transactional
    public boolean verifyOtp(String email, String otp) {
        Optional<OtpToken> opt = otpRepo.findFirstByEmailAndUsedFalseOrderByExpiresAtDesc(email);
        if (opt.isEmpty()) return false;

        OtpToken token = opt.get();
        if (token.isUsed()) return false;
        if (token.getExpiresAt().isBefore(LocalDateTime.now())) return false;
        if (!token.getOtp().equals(otp)) return false;

        token.setUsed(true);
        otpRepo.save(token);
        otpRepo.deleteAllByEmail(email);
        return true;
    }
}

