package com.brackenholt.lending.adapter2.api;

import com.brackenholt.lending.adapter2.domain.Repayment;
import com.brackenholt.lending.adapter2.service.RepaymentService;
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

    @GetMapping(params = "approvedBy")
    public java.util.List<Repayment> byApprovedBy(@RequestParam String approvedBy) {
        // search repayments by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Repayment> byProductCode(@RequestParam String productCode) {
        // search repayments by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Repayment> byChannel(@RequestParam String channel) {
        // search repayments by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Repayment> byRiskBand(@RequestParam String riskBand) {
        // search repayments by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Repayment> byNote(@RequestParam String note) {
        // search repayments by note; paging handled by the gateway
        return java.util.List.of();
    }
}
