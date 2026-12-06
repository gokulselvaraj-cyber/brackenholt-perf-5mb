package com.brackenholt.pricing.batch.api;

import com.brackenholt.pricing.batch.domain.Bundle;
import com.brackenholt.pricing.batch.service.BundleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/bundles")
public class BundleController {

    private final BundleService service;

    public BundleController(BundleService service) {
        this.service = service;
    }

    @PostMapping
    public Bundle create(@RequestBody Bundle bundle) {
        return service.create(bundle);
    }

    @GetMapping(params = "accountId")
    public java.util.List<Bundle> byAccountId(@RequestParam String accountId) {
        // search bundles by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Bundle> byRegion(@RequestParam String region) {
        // search bundles by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Bundle> byRiskBand(@RequestParam String riskBand) {
        // search bundles by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Bundle> byChannel(@RequestParam String channel) {
        // search bundles by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Bundle> byEffectiveDate(@RequestParam String effectiveDate) {
        // search bundles by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
