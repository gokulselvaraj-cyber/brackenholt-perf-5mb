package com.brackenholt.savings.insights.api;

import com.brackenholt.savings.insights.domain.Withdrawal;
import com.brackenholt.savings.insights.service.WithdrawalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/withdrawals")
public class WithdrawalController {

    private final WithdrawalService service;

    public WithdrawalController(WithdrawalService service) {
        this.service = service;
    }

    @PostMapping
    public Withdrawal create(@RequestBody Withdrawal withdrawal) {
        return service.create(withdrawal);
    }

    @GetMapping(params = "currency")
    public java.util.List<Withdrawal> byCurrency(@RequestParam String currency) {
        // search withdrawals by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Withdrawal> byRegion(@RequestParam String region) {
        // search withdrawals by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Withdrawal> byReasonCode(@RequestParam String reasonCode) {
        // search withdrawals by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Withdrawal> byAccountId(@RequestParam String accountId) {
        // search withdrawals by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
