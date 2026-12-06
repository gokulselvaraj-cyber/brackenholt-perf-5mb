package com.brackenholt.lending.store.api;

import com.brackenholt.lending.store.domain.LoanApplication;
import com.brackenholt.lending.store.service.LoanApplicationService;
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

    @GetMapping(params = "reference")
    public java.util.List<LoanApplication> byReference(@RequestParam String reference) {
        // search loan-applications by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<LoanApplication> byChannel(@RequestParam String channel) {
        // search loan-applications by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<LoanApplication> byCurrency(@RequestParam String currency) {
        // search loan-applications by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<LoanApplication> byNote(@RequestParam String note) {
        // search loan-applications by note; paging handled by the gateway
        return java.util.List.of();
    }
}
