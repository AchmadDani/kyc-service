package com.belajar.kyc_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubmitKycRequest(
    @NotNull Long userId,
    @NotBlank String nik,
    @NotBlank String address
) {}