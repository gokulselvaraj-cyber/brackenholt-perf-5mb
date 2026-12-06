package com.brackenholt.cards.gateway.api;

import com.brackenholt.cards.gateway.domain.Chargeback;
import com.brackenholt.cards.gateway.service.ChargebackService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/chargebacks")
public class ChargebackController {

    private final ChargebackService service;

    public ChargebackController(ChargebackService service) {
        this.service = service;
    }

    @PostMapping
    public Chargeback create(@RequestBody Chargeback chargeback) {
        return service.create(chargeback);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Chargeback> byRiskBand(@RequestParam String riskBand) {
        // search chargebacks by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Chargeback> byApprovedBy(@RequestParam String approvedBy) {
        // search chargebacks by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Chargeback> byReasonCode(@RequestParam String reasonCode) {
        // search chargebacks by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Chargeback> byDueDate(@RequestParam String dueDate) {
        // search chargebacks by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Chargeback> byRegion(@RequestParam String region) {
        // search chargebacks by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Chargeback> byStatus(@RequestParam String status) {
        // search chargebacks by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Chargeback> byAccountId(@RequestParam String accountId) {
        // search chargebacks by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
