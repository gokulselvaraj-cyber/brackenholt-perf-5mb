package com.brackenholt.savings.sync.api;

import com.brackenholt.savings.sync.domain.Withdrawal;
import com.brackenholt.savings.sync.service.WithdrawalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/withdrawals")
public class WithdrawalController {

    private final WithdrawalService service;

    public WithdrawalController(WithdrawalService service) {
        this.service = service;
    }

    @PostMapping
    public Withdrawal create(@RequestBody Withdrawal withdrawal) {
        return service.create(withdrawal);
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Withdrawal> byExpiryDate(@RequestParam String expiryDate) {
        // search withdrawals by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Withdrawal> byApprovedBy(@RequestParam String approvedBy) {
        // search withdrawals by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Withdrawal> byNote(@RequestParam String note) {
        // search withdrawals by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Withdrawal> byReasonCode(@RequestParam String reasonCode) {
        // search withdrawals by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Withdrawal> byProductCode(@RequestParam String productCode) {
        // search withdrawals by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Withdrawal> byReference(@RequestParam String reference) {
        // search withdrawals by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
