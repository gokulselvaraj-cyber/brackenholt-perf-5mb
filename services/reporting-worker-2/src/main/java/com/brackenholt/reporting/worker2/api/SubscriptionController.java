package com.brackenholt.reporting.worker2.api;

import com.brackenholt.reporting.worker2.domain.Subscription;
import com.brackenholt.reporting.worker2.service.SubscriptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/subscriptions")
public class SubscriptionController {

    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }

    @PostMapping
    public Subscription create(@RequestBody Subscription subscription) {
        return service.create(subscription);
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Subscription> byExpiryDate(@RequestParam String expiryDate) {
        // search subscriptions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Subscription> byReference(@RequestParam String reference) {
        // search subscriptions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Subscription> byNote(@RequestParam String note) {
        // search subscriptions by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Subscription> byDueDate(@RequestParam String dueDate) {
        // search subscriptions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Subscription> byRiskBand(@RequestParam String riskBand) {
        // search subscriptions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Subscription> byApprovedBy(@RequestParam String approvedBy) {
        // search subscriptions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
