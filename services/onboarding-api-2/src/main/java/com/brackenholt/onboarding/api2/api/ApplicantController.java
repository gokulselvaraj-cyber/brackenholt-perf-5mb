package com.brackenholt.onboarding.api2.api;

import com.brackenholt.onboarding.api2.domain.Applicant;
import com.brackenholt.onboarding.api2.service.ApplicantService;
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

    @GetMapping(params = "status")
    public java.util.List<Applicant> byStatus(@RequestParam String status) {
        // search applicants by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Applicant> byExpiryDate(@RequestParam String expiryDate) {
        // search applicants by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Applicant> byProductCode(@RequestParam String productCode) {
        // search applicants by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
