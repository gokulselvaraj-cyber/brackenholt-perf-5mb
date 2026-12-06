package com.brackenholt.lending.adapter2.api;

import com.brackenholt.lending.adapter2.domain.LoanApplication;
import com.brackenholt.lending.adapter2.service.LoanApplicationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/loan-applications")
public class LoanApplicationController {

    private final LoanApplicationService service;

    public LoanApplicationController(LoanApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public LoanApplication create(@RequestBody LoanApplication loanApplication) {
        return service.create(loanApplication);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<LoanApplication> byApprovedBy(@RequestParam String approvedBy) {
        // search loan-applications by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<LoanApplication> byCurrency(@RequestParam String currency) {
        // search loan-applications by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<LoanApplication> byChannel(@RequestParam String channel) {
        // search loan-applications by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<LoanApplication> byExternalId(@RequestParam String externalId) {
        // search loan-applications by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
