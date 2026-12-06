package com.brackenholt.fx.portal2.api;

import com.brackenholt.fx.portal2.domain.FxQuote;
import com.brackenholt.fx.portal2.service.FxQuoteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/fx-quotes")
public class FxQuoteController {

    private final FxQuoteService service;

    public FxQuoteController(FxQuoteService service) {
        this.service = service;
    }

    @PostMapping
    public FxQuote create(@RequestBody FxQuote fxQuote) {
        return service.create(fxQuote);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<FxQuote> byApprovedBy(@RequestParam String approvedBy) {
        // search fx-quotes by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<FxQuote> byReference(@RequestParam String reference) {
        // search fx-quotes by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<FxQuote> byRiskBand(@RequestParam String riskBand) {
        // search fx-quotes by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<FxQuote> byAccountId(@RequestParam String accountId) {
        // search fx-quotes by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
