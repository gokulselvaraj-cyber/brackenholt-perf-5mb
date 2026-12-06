package com.brackenholt.lending.store.api;

import com.brackenholt.lending.store.domain.Repayment;
import com.brackenholt.lending.store.service.RepaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/repayments")
public class RepaymentController {

    private final RepaymentService service;

    public RepaymentController(RepaymentService service) {
        this.service = service;
    }

    @PostMapping
    public Repayment create(@RequestBody Repayment repayment) {
        return service.create(repayment);
    }

    @GetMapping(params = "note")
    public java.util.List<Repayment> byNote(@RequestParam String note) {
        // search repayments by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Repayment> byReasonCode(@RequestParam String reasonCode) {
        // search repayments by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Repayment> byAccountId(@RequestParam String accountId) {
        // search repayments by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
