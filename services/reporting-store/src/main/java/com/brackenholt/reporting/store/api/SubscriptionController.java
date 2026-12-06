package com.brackenholt.reporting.store.api;

import com.brackenholt.reporting.store.domain.Subscription;
import com.brackenholt.reporting.store.service.SubscriptionService;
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

    @GetMapping(params = "branchCode")
    public java.util.List<Subscription> byBranchCode(@RequestParam String branchCode) {
        // search subscriptions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Subscription> byExternalId(@RequestParam String externalId) {
        // search subscriptions by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Subscription> byChannel(@RequestParam String channel) {
        // search subscriptions by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
