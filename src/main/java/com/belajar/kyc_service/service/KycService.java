package com.belajar.kyc_service.service;

import org.springframework.stereotype.Service;

import com.belajar.kyc_service.dto.KycApplicationResponse;
import com.belajar.kyc_service.dto.SubmitKycRequest;
import com.belajar.kyc_service.entity.KycApplication;
import com.belajar.kyc_service.entity.User;
import com.belajar.kyc_service.repository.KycApplicationRepository;
import com.belajar.kyc_service.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class KycService {
    private final UserRepository userRepository;
    private final KycApplicationRepository kycApplicationRepository;

    public KycService(UserRepository userRepository, KycApplicationRepository kycApplicationRepository) {
        this.userRepository = userRepository;
        this.kycApplicationRepository = kycApplicationRepository;
    }
    
    @Transactional
    public KycApplicationResponse submit(SubmitKycRequest req) {
        User user = userRepository.findById(req.userId())
            .orElseThrow(() -> new IllegalArgumentException("User not found"));

        KycApplication app = new KycApplication();
        app.setUser(user);
        app.setNik(req.nik());
        app.setAddress(req.address());

        KycApplication saved = kycApplicationRepository.save(app);
        return toResponse(saved);
    }

    public KycApplicationResponse getById(Long id) {
        KycApplication app = kycApplicationRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Kyc application not found"));
            return toResponse(app);
    }

    private KycApplicationResponse toResponse(KycApplication app) {
        return new KycApplicationResponse(
            app.getId(),
            app.getUser().getId(),
            app.getNik(),
            app.getAddress(),
            app.getStatus(),
            app.getReviewerName(),
            app.getRejectReason(),
            app.getCreatedAt(),
            app.getReviewedAt()
        );
    }
}
 