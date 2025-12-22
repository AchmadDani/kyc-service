package com.belajar.kyc_service.dto;

import java.time.Instant;

import com.belajar.kyc_service.entity.KycStatus;

public record KycApplicationResponse(
    Long id,
    Long userid,
    String nik,
    String address,
    KycStatus status,
    String reviewerName,
    String rejectReason,
    Instant createdAt,
    Instant reviewAt
) {
}