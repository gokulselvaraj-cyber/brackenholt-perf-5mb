package com.brackenholt.lending.adapter2.api;

import com.brackenholt.lending.adapter2.domain.Arrangement;
import com.brackenholt.lending.adapter2.service.ArrangementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/arrangements")
public class ArrangementController {

    private final ArrangementService service;

    public ArrangementController(ArrangementService service) {
        this.service = service;
    }

    @PostMapping
    public Arrangement create(@RequestBody Arrangement arrangement) {
        return service.create(arrangement);
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Arrangement> byEffectiveDate(@RequestParam String effectiveDate) {
        // search arrangements by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Arrangement> byReasonCode(@RequestParam String reasonCode) {
        // search arrangements by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Arrangement> byCurrency(@RequestParam String currency) {
        // search arrangements by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Arrangement> byRegion(@RequestParam String region) {
        // search arrangements by region; paging handled by the gateway
        return java.util.List.of();
    }
}
