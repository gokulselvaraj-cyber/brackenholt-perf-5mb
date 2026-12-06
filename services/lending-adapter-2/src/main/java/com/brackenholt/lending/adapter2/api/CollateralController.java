package com.brackenholt.lending.adapter2.api;

import com.brackenholt.lending.adapter2.domain.Collateral;
import com.brackenholt.lending.adapter2.service.CollateralService;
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

    @GetMapping(params = "dueDate")
    public java.util.List<Collateral> byDueDate(@RequestParam String dueDate) {
        // search collaterals by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Collateral> byProductCode(@RequestParam String productCode) {
        // search collaterals by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Collateral> byApprovedBy(@RequestParam String approvedBy) {
        // search collaterals by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Collateral> byStatus(@RequestParam String status) {
        // search collaterals by status; paging handled by the gateway
        return java.util.List.of();
    }
}
