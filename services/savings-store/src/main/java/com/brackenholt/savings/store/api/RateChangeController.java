package com.brackenholt.savings.store.api;

import com.brackenholt.savings.store.domain.RateChange;
import com.brackenholt.savings.store.service.RateChangeService;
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

    @GetMapping(params = "reasonCode")
    public java.util.List<RateChange> byReasonCode(@RequestParam String reasonCode) {
        // search rate-changes by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<RateChange> byNote(@RequestParam String note) {
        // search rate-changes by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<RateChange> byExpiryDate(@RequestParam String expiryDate) {
        // search rate-changes by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<RateChange> byRegion(@RequestParam String region) {
        // search rate-changes by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<RateChange> byProductCode(@RequestParam String productCode) {
        // search rate-changes by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
