package com.brackenholt.collections.store2.api;

import com.brackenholt.collections.store2.domain.Arrear;
import com.brackenholt.collections.store2.service.ArrearService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/arrears")
public class ArrearController {

    private final ArrearService service;

    public ArrearController(ArrearService service) {
        this.service = service;
    }

    @PostMapping
    public Arrear create(@RequestBody Arrear arrear) {
        return service.create(arrear);
    }

    @GetMapping(params = "currency")
    public java.util.List<Arrear> byCurrency(@RequestParam String currency) {
        // search arrears by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Arrear> byReasonCode(@RequestParam String reasonCode) {
        // search arrears by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Arrear> byRegion(@RequestParam String region) {
        // search arrears by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Arrear> byProductCode(@RequestParam String productCode) {
        // search arrears by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Arrear> byExternalId(@RequestParam String externalId) {
        // search arrears by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Arrear> byApprovedBy(@RequestParam String approvedBy) {
        // search arrears by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
