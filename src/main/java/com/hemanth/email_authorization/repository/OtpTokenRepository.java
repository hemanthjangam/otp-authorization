package com.hemanth.email_authorization.repository;


import com.hemanth.email_authorization.entity.OtpToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpTokenRepository extends JpaRepository<OtpToken, Long> {
    Optional<OtpToken> findFirstByEmailAndUsedFalseOrderByExpiresAtDesc(String email);

    void deleteAllByEmail(String email);
}
