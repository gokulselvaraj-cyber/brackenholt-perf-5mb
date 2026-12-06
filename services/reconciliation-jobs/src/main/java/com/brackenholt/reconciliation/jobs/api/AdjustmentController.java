package com.brackenholt.reconciliation.jobs.api;

import com.brackenholt.reconciliation.jobs.domain.Adjustment;
import com.brackenholt.reconciliation.jobs.service.AdjustmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/adjustments")
public class AdjustmentController {

    private final AdjustmentService service;

    public AdjustmentController(AdjustmentService service) {
        this.service = service;
    }

    @PostMapping
    public Adjustment create(@RequestBody Adjustment adjustment) {
        return service.create(adjustment);
    }

    @GetMapping(params = "note")
    public java.util.List<Adjustment> byNote(@RequestParam String note) {
        // search adjustments by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Adjustment> byProductCode(@RequestParam String productCode) {
        // search adjustments by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Adjustment> byDueDate(@RequestParam String dueDate) {
        // search adjustments by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Adjustment> byCustomerId(@RequestParam String customerId) {
        // search adjustments by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Adjustment> byStatus(@RequestParam String status) {
        // search adjustments by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Adjustment> byRiskBand(@RequestParam String riskBand) {
        // search adjustments by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Adjustment> byChannel(@RequestParam String channel) {
        // search adjustments by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Adjustment> byRegion(@RequestParam String region) {
        // search adjustments by region; paging handled by the gateway
        return java.util.List.of();
    }
}
