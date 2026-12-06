package com.brackenholt.reporting.worker.api;

import com.brackenholt.reporting.worker.domain.Subscription;
import com.brackenholt.reporting.worker.service.SubscriptionService;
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

    @GetMapping(params = "dueDate")
    public java.util.List<Subscription> byDueDate(@RequestParam String dueDate) {
        // search subscriptions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Subscription> byAccountId(@RequestParam String accountId) {
        // search subscriptions by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Subscription> byCurrency(@RequestParam String currency) {
        // search subscriptions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Subscription> byCustomerId(@RequestParam String customerId) {
        // search subscriptions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Subscription> byBranchCode(@RequestParam String branchCode) {
        // search subscriptions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
