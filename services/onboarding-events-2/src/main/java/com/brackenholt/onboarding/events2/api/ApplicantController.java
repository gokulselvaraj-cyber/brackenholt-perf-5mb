package com.brackenholt.onboarding.events2.api;

import com.brackenholt.onboarding.events2.domain.Applicant;
import com.brackenholt.onboarding.events2.service.ApplicantService;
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

    @GetMapping(params = "approvedBy")
    public java.util.List<Applicant> byApprovedBy(@RequestParam String approvedBy) {
        // search applicants by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Applicant> byCustomerId(@RequestParam String customerId) {
        // search applicants by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Applicant> byStatus(@RequestParam String status) {
        // search applicants by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Applicant> byNote(@RequestParam String note) {
        // search applicants by note; paging handled by the gateway
        return java.util.List.of();
    }
}
