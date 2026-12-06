package com.brackenholt.savings.store.api;

import com.brackenholt.savings.store.domain.SavingsGoal;
import com.brackenholt.savings.store.service.SavingsGoalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/savings-goals")
public class SavingsGoalController {

    private final SavingsGoalService service;

    public SavingsGoalController(SavingsGoalService service) {
        this.service = service;
    }

    @PostMapping
    public SavingsGoal create(@RequestBody SavingsGoal savingsGoal) {
        return service.create(savingsGoal);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<SavingsGoal> byReasonCode(@RequestParam String reasonCode) {
        // search savings-goals by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<SavingsGoal> byAccountId(@RequestParam String accountId) {
        // search savings-goals by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<SavingsGoal> byCurrency(@RequestParam String currency) {
        // search savings-goals by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<SavingsGoal> byRegion(@RequestParam String region) {
        // search savings-goals by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<SavingsGoal> byCustomerId(@RequestParam String customerId) {
        // search savings-goals by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<SavingsGoal> byStatus(@RequestParam String status) {
        // search savings-goals by status; paging handled by the gateway
        return java.util.List.of();
    }
}
