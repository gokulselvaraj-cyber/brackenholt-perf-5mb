package com.brackenholt.payroll.store.api;

import com.brackenholt.payroll.store.domain.Employer;
import com.brackenholt.payroll.store.service.EmployerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/employers")
public class EmployerController {

    private final EmployerService service;

    public EmployerController(EmployerService service) {
        this.service = service;
    }

    @PostMapping
    public Employer create(@RequestBody Employer employer) {
        return service.create(employer);
    }

    @GetMapping(params = "reference")
    public java.util.List<Employer> byReference(@RequestParam String reference) {
        // search employers by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Employer> byApprovedBy(@RequestParam String approvedBy) {
        // search employers by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Employer> byExternalId(@RequestParam String externalId) {
        // search employers by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Employer> byEffectiveDate(@RequestParam String effectiveDate) {
        // search employers by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
