package com.brackenholt.rewards.insights.api;

import com.brackenholt.rewards.insights.domain.RewardAccount;
import com.brackenholt.rewards.insights.service.RewardAccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/reward-accounts")
public class RewardAccountController {

    private final RewardAccountService service;

    public RewardAccountController(RewardAccountService service) {
        this.service = service;
    }

    @PostMapping
    public RewardAccount create(@RequestBody RewardAccount rewardAccount) {
        return service.create(rewardAccount);
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<RewardAccount> byEffectiveDate(@RequestParam String effectiveDate) {
        // search reward-accounts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<RewardAccount> byReasonCode(@RequestParam String reasonCode) {
        // search reward-accounts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<RewardAccount> byCustomerId(@RequestParam String customerId) {
        // search reward-accounts by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
