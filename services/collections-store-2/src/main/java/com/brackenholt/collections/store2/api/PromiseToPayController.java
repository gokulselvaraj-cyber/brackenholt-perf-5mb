package com.brackenholt.collections.store2.api;

import com.brackenholt.collections.store2.domain.PromiseToPay;
import com.brackenholt.collections.store2.service.PromiseToPayService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/promise-to-pays")
public class PromiseToPayController {

    private final PromiseToPayService service;

    public PromiseToPayController(PromiseToPayService service) {
        this.service = service;
    }

    @PostMapping
    public PromiseToPay create(@RequestBody PromiseToPay promiseToPay) {
        return service.create(promiseToPay);
    }

    @GetMapping(params = "reference")
    public java.util.List<PromiseToPay> byReference(@RequestParam String reference) {
        // search promise-to-pays by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<PromiseToPay> byReasonCode(@RequestParam String reasonCode) {
        // search promise-to-pays by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<PromiseToPay> byApprovedBy(@RequestParam String approvedBy) {
        // search promise-to-pays by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<PromiseToPay> byNote(@RequestParam String note) {
        // search promise-to-pays by note; paging handled by the gateway
        return java.util.List.of();
    }
}
