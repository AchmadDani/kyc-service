package com.belajar.kyc_service.controller;

import com.belajar.kyc_service.dto.KycApplicationResponse;
import com.belajar.kyc_service.dto.SubmitKycRequest;
import com.belajar.kyc_service.service.KycService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "KYC")
@RestController
@RequestMapping("/kyc")
public class KycController {

    private final KycService kycService;

    public KycController(KycService kycService) {
        this.kycService = kycService;
    }

    @Operation(summary = "Submit a KYC application")
    @PostMapping("/submit")
    @ResponseStatus(HttpStatus.CREATED)
    public KycApplicationResponse submit(@Valid @RequestBody SubmitKycRequest req) {
        return kycService.submit(req);
    }

    @Operation(summary = "Get a KYC application by id")
    @GetMapping("/{id}")
    public KycApplicationResponse get(@PathVariable Long id) {
        return kycService.getById(id);
    }
}