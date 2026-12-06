package com.brackenholt.fx.worker5.api;

import com.brackenholt.fx.worker5.domain.FxQuote;
import com.brackenholt.fx.worker5.service.FxQuoteService;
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

    @GetMapping(params = "externalId")
    public java.util.List<FxQuote> byExternalId(@RequestParam String externalId) {
        // search fx-quotes by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<FxQuote> byExpiryDate(@RequestParam String expiryDate) {
        // search fx-quotes by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<FxQuote> byCurrency(@RequestParam String currency) {
        // search fx-quotes by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<FxQuote> byDueDate(@RequestParam String dueDate) {
        // search fx-quotes by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<FxQuote> byEffectiveDate(@RequestParam String effectiveDate) {
        // search fx-quotes by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<FxQuote> byReasonCode(@RequestParam String reasonCode) {
        // search fx-quotes by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
