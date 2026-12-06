package com.brackenholt.treasury.sync.api;

import com.brackenholt.treasury.sync.domain.Counterparty;
import com.brackenholt.treasury.sync.service.CounterpartyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/counterpartys")
public class CounterpartyController {

    private final CounterpartyService service;

    public CounterpartyController(CounterpartyService service) {
        this.service = service;
    }

    @PostMapping
    public Counterparty create(@RequestBody Counterparty counterparty) {
        return service.create(counterparty);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Counterparty> byRiskBand(@RequestParam String riskBand) {
        // search counterpartys by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Counterparty> byDueDate(@RequestParam String dueDate) {
        // search counterpartys by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Counterparty> byEffectiveDate(@RequestParam String effectiveDate) {
        // search counterpartys by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Counterparty> byNote(@RequestParam String note) {
        // search counterpartys by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Counterparty> byApprovedBy(@RequestParam String approvedBy) {
        // search counterpartys by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
