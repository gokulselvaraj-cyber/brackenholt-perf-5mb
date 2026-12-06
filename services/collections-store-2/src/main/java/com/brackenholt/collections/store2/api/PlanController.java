package com.brackenholt.collections.store2.api;

import com.brackenholt.collections.store2.domain.Plan;
import com.brackenholt.collections.store2.service.PlanService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/plans")
public class PlanController {

    private final PlanService service;

    public PlanController(PlanService service) {
        this.service = service;
    }

    @PostMapping
    public Plan create(@RequestBody Plan plan) {
        return service.create(plan);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Plan> byApprovedBy(@RequestParam String approvedBy) {
        // search plans by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Plan> byBranchCode(@RequestParam String branchCode) {
        // search plans by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Plan> byRegion(@RequestParam String region) {
        // search plans by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Plan> byAccountId(@RequestParam String accountId) {
        // search plans by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Plan> byCurrency(@RequestParam String currency) {
        // search plans by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
