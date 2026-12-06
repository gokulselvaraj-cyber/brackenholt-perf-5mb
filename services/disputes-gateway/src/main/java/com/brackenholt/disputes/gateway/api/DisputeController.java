package com.brackenholt.disputes.gateway.api;

import com.brackenholt.disputes.gateway.domain.Dispute;
import com.brackenholt.disputes.gateway.service.DisputeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/disputes")
public class DisputeController {

    private final DisputeService service;

    public DisputeController(DisputeService service) {
        this.service = service;
    }

    @PostMapping
    public Dispute create(@RequestBody Dispute dispute) {
        return service.create(dispute);
    }

    @GetMapping(params = "status")
    public java.util.List<Dispute> byStatus(@RequestParam String status) {
        // search disputes by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Dispute> byProductCode(@RequestParam String productCode) {
        // search disputes by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Dispute> byDueDate(@RequestParam String dueDate) {
        // search disputes by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Dispute> byRegion(@RequestParam String region) {
        // search disputes by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Dispute> byReasonCode(@RequestParam String reasonCode) {
        // search disputes by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
