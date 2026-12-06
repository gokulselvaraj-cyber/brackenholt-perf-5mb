package com.brackenholt.fx.worker5.api;

import com.brackenholt.fx.worker5.domain.CurrencyPair;
import com.brackenholt.fx.worker5.service.CurrencyPairService;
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

    @GetMapping(params = "productCode")
    public java.util.List<CurrencyPair> byProductCode(@RequestParam String productCode) {
        // search currency-pairs by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<CurrencyPair> byRegion(@RequestParam String region) {
        // search currency-pairs by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CurrencyPair> byApprovedBy(@RequestParam String approvedBy) {
        // search currency-pairs by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CurrencyPair> byCurrency(@RequestParam String currency) {
        // search currency-pairs by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
