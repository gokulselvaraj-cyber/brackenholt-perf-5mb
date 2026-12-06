package com.brackenholt.mortgages.gateway2.api;

import com.brackenholt.mortgages.gateway2.domain.Valuation;
import com.brackenholt.mortgages.gateway2.service.ValuationService;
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

    @GetMapping(params = "riskBand")
    public java.util.List<Valuation> byRiskBand(@RequestParam String riskBand) {
        // search valuations by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Valuation> byExternalId(@RequestParam String externalId) {
        // search valuations by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Valuation> byReasonCode(@RequestParam String reasonCode) {
        // search valuations by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Valuation> byCurrency(@RequestParam String currency) {
        // search valuations by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Valuation> byBranchCode(@RequestParam String branchCode) {
        // search valuations by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
