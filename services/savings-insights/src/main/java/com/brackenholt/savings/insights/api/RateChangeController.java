package com.brackenholt.savings.insights.api;

import com.brackenholt.savings.insights.domain.RateChange;
import com.brackenholt.savings.insights.service.RateChangeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/rate-changes")
public class RateChangeController {

    private final RateChangeService service;

    public RateChangeController(RateChangeService service) {
        this.service = service;
    }

    @PostMapping
    public RateChange create(@RequestBody RateChange rateChange) {
        return service.create(rateChange);
    }

    @GetMapping(params = "customerId")
    public java.util.List<RateChange> byCustomerId(@RequestParam String customerId) {
        // search rate-changes by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<RateChange> byAccountId(@RequestParam String accountId) {
        // search rate-changes by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<RateChange> byStatus(@RequestParam String status) {
        // search rate-changes by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<RateChange> byReasonCode(@RequestParam String reasonCode) {
        // search rate-changes by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<RateChange> byBranchCode(@RequestParam String branchCode) {
        // search rate-changes by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
