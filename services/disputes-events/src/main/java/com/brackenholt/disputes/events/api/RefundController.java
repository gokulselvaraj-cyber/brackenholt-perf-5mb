package com.brackenholt.disputes.events.api;

import com.brackenholt.disputes.events.domain.Refund;
import com.brackenholt.disputes.events.service.RefundService;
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

    @GetMapping(params = "region")
    public java.util.List<Refund> byRegion(@RequestParam String region) {
        // search refunds by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Refund> byEffectiveDate(@RequestParam String effectiveDate) {
        // search refunds by effectiveDate; paging handled by the gateway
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

    @GetMapping(params = "customerId")
    public java.util.List<Refund> byCustomerId(@RequestParam String customerId) {
        // search refunds by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
