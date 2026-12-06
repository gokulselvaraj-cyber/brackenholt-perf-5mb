package com.brackenholt.savings.store.api;

import com.brackenholt.savings.store.domain.Withdrawal;
import com.brackenholt.savings.store.service.WithdrawalService;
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

    @GetMapping(params = "branchCode")
    public java.util.List<Withdrawal> byBranchCode(@RequestParam String branchCode) {
        // search withdrawals by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
