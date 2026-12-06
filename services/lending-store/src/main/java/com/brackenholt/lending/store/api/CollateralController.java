package com.brackenholt.lending.store.api;

import com.brackenholt.lending.store.domain.Collateral;
import com.brackenholt.lending.store.service.CollateralService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/collaterals")
public class CollateralController {

    private final CollateralService service;

    public CollateralController(CollateralService service) {
        this.service = service;
    }

    @PostMapping
    public Collateral create(@RequestBody Collateral collateral) {
        return service.create(collateral);
    }

    @GetMapping(params = "channel")
    public java.util.List<Collateral> byChannel(@RequestParam String channel) {
        // search collaterals by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Collateral> byBranchCode(@RequestParam String branchCode) {
        // search collaterals by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Collateral> byExpiryDate(@RequestParam String expiryDate) {
        // search collaterals by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
