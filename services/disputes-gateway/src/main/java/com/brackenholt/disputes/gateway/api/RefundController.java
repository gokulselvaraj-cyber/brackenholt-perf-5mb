package com.brackenholt.disputes.gateway.api;

import com.brackenholt.disputes.gateway.domain.Refund;
import com.brackenholt.disputes.gateway.service.RefundService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/refunds")
public class RefundController {

    private final RefundService service;

    public RefundController(RefundService service) {
        this.service = service;
    }

    @PostMapping
    public Refund create(@RequestBody Refund refund) {
        return service.create(refund);
    }

    @GetMapping(params = "reference")
    public java.util.List<Refund> byReference(@RequestParam String reference) {
        // search refunds by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Refund> byBranchCode(@RequestParam String branchCode) {
        // search refunds by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Refund> byChannel(@RequestParam String channel) {
        // search refunds by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Refund> byDueDate(@RequestParam String dueDate) {
        // search refunds by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Refund> byCustomerId(@RequestParam String customerId) {
        // search refunds by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
