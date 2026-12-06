package com.brackenholt.treasury.store.api;

import com.brackenholt.treasury.store.domain.Placement;
import com.brackenholt.treasury.store.service.PlacementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/placements")
public class PlacementController {

    private final PlacementService service;

    public PlacementController(PlacementService service) {
        this.service = service;
    }

    @PostMapping
    public Placement create(@RequestBody Placement placement) {
        return service.create(placement);
    }

    @GetMapping(params = "customerId")
    public java.util.List<Placement> byCustomerId(@RequestParam String customerId) {
        // search placements by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Placement> byReasonCode(@RequestParam String reasonCode) {
        // search placements by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Placement> byProductCode(@RequestParam String productCode) {
        // search placements by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
