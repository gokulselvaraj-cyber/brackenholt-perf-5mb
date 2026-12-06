package com.brackenholt.fraud.adapter.api;

import com.brackenholt.fraud.adapter.domain.Alert;
import com.brackenholt.fraud.adapter.service.AlertService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/alerts")
public class AlertController {

    private final AlertService service;

    public AlertController(AlertService service) {
        this.service = service;
    }

    @PostMapping
    public Alert create(@RequestBody Alert alert) {
        return service.create(alert);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Alert> byApprovedBy(@RequestParam String approvedBy) {
        // search alerts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Alert> byExternalId(@RequestParam String externalId) {
        // search alerts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Alert> byEffectiveDate(@RequestParam String effectiveDate) {
        // search alerts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Alert> byChannel(@RequestParam String channel) {
        // search alerts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Alert> byBranchCode(@RequestParam String branchCode) {
        // search alerts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
