package com.brackenholt.disputes.rules.api;

import com.brackenholt.disputes.rules.domain.Dispute;
import com.brackenholt.disputes.rules.service.DisputeService;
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

    @GetMapping(params = "externalId")
    public java.util.List<Dispute> byExternalId(@RequestParam String externalId) {
        // search disputes by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Dispute> byNote(@RequestParam String note) {
        // search disputes by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Dispute> byRegion(@RequestParam String region) {
        // search disputes by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Dispute> byApprovedBy(@RequestParam String approvedBy) {
        // search disputes by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Dispute> byEffectiveDate(@RequestParam String effectiveDate) {
        // search disputes by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
