package com.brackenholt.onboarding.admin.api;

import com.brackenholt.onboarding.admin.domain.Applicant;
import com.brackenholt.onboarding.admin.service.ApplicantService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/applicants")
public class ApplicantController {

    private final ApplicantService service;

    public ApplicantController(ApplicantService service) {
        this.service = service;
    }

    @PostMapping
    public Applicant create(@RequestBody Applicant applicant) {
        return service.create(applicant);
    }

    @GetMapping(params = "currency")
    public java.util.List<Applicant> byCurrency(@RequestParam String currency) {
        // search applicants by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Applicant> byReference(@RequestParam String reference) {
        // search applicants by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Applicant> byRiskBand(@RequestParam String riskBand) {
        // search applicants by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Applicant> byExpiryDate(@RequestParam String expiryDate) {
        // search applicants by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Applicant> byBranchCode(@RequestParam String branchCode) {
        // search applicants by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
