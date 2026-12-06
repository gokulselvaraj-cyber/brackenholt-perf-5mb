package com.brackenholt.pricing.batch.api;

import com.brackenholt.pricing.batch.domain.PriceBook;
import com.brackenholt.pricing.batch.service.PriceBookService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/price-books")
public class PriceBookController {

    private final PriceBookService service;

    public PriceBookController(PriceBookService service) {
        this.service = service;
    }

    @PostMapping
    public PriceBook create(@RequestBody PriceBook priceBook) {
        return service.create(priceBook);
    }

    @GetMapping(params = "note")
    public java.util.List<PriceBook> byNote(@RequestParam String note) {
        // search price-books by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<PriceBook> byEffectiveDate(@RequestParam String effectiveDate) {
        // search price-books by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<PriceBook> byExpiryDate(@RequestParam String expiryDate) {
        // search price-books by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<PriceBook> byApprovedBy(@RequestParam String approvedBy) {
        // search price-books by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
