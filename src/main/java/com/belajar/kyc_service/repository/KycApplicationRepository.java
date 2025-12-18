package com.belajar.kyc_service.repository;

import com.belajar.kyc_service.entity.KycApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KycApplicationRepository extends JpaRepository<KycApplication, Long> {
    Optional<KycApplication> findTopByUserIdOrderByCreatedAtDesc(Long userId);
}
