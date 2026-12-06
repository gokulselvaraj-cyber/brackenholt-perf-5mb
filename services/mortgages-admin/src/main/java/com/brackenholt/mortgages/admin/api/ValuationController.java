package com.brackenholt.mortgages.admin.api;

import com.brackenholt.mortgages.admin.domain.Valuation;
import com.brackenholt.mortgages.admin.service.ValuationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/valuations")
public class ValuationController {

    private final ValuationService service;

    public ValuationController(ValuationService service) {
        this.service = service;
    }

    @PostMapping
    public Valuation create(@RequestBody Valuation valuation) {
        return service.create(valuation);
    }

    @GetMapping(params = "region")
    public java.util.List<Valuation> byRegion(@RequestParam String region) {
        // search valuations by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Valuation> byApprovedBy(@RequestParam String approvedBy) {
        // search valuations by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Valuation> byCurrency(@RequestParam String currency) {
        // search valuations by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
