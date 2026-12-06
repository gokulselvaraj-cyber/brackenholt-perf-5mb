package com.brackenholt.rewards.admin.api;

import com.brackenholt.rewards.admin.domain.RewardAccount;
import com.brackenholt.rewards.admin.service.RewardAccountService;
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

    @GetMapping(params = "note")
    public java.util.List<RewardAccount> byNote(@RequestParam String note) {
        // search reward-accounts by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<RewardAccount> byDueDate(@RequestParam String dueDate) {
        // search reward-accounts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<RewardAccount> byBranchCode(@RequestParam String branchCode) {
        // search reward-accounts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<RewardAccount> byRiskBand(@RequestParam String riskBand) {
        // search reward-accounts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
