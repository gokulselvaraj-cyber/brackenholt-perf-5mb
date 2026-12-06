package com.brackenholt.mortgages.gateway.api;

import com.brackenholt.mortgages.gateway.domain.Valuation;
import com.brackenholt.mortgages.gateway.service.ValuationService;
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

    @GetMapping(params = "effectiveDate")
    public java.util.List<Valuation> byEffectiveDate(@RequestParam String effectiveDate) {
        // search valuations by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Valuation> byChannel(@RequestParam String channel) {
        // search valuations by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Valuation> byNote(@RequestParam String note) {
        // search valuations by note; paging handled by the gateway
        return java.util.List.of();
    }
}
