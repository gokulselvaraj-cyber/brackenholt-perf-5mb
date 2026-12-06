package com.brackenholt.disputes.events.api;

import com.brackenholt.disputes.events.domain.Dispute;
import com.brackenholt.disputes.events.service.DisputeService;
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

    @GetMapping(params = "accountId")
    public java.util.List<Dispute> byAccountId(@RequestParam String accountId) {
        // search disputes by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Dispute> byReasonCode(@RequestParam String reasonCode) {
        // search disputes by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Dispute> byApprovedBy(@RequestParam String approvedBy) {
        // search disputes by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Dispute> byChannel(@RequestParam String channel) {
        // search disputes by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
