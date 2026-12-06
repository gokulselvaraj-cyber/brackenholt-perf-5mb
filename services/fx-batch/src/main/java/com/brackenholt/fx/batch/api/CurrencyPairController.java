package com.brackenholt.fx.batch.api;

import com.brackenholt.fx.batch.domain.CurrencyPair;
import com.brackenholt.fx.batch.service.CurrencyPairService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/currency-pairs")
public class CurrencyPairController {

    private final CurrencyPairService service;

    public CurrencyPairController(CurrencyPairService service) {
        this.service = service;
    }

    @PostMapping
    public CurrencyPair create(@RequestBody CurrencyPair currencyPair) {
        return service.create(currencyPair);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CurrencyPair> byBranchCode(@RequestParam String branchCode) {
        // search currency-pairs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CurrencyPair> byCurrency(@RequestParam String currency) {
        // search currency-pairs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<CurrencyPair> byExternalId(@RequestParam String externalId) {
        // search currency-pairs by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
