package com.brackenholt.savings.insights.api;

import com.brackenholt.savings.insights.domain.Deposit;
import com.brackenholt.savings.insights.service.DepositService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/deposits")
public class DepositController {

    private final DepositService service;

    public DepositController(DepositService service) {
        this.service = service;
    }

    @PostMapping
    public Deposit create(@RequestBody Deposit deposit) {
        return service.create(deposit);
    }

    @GetMapping(params = "channel")
    public java.util.List<Deposit> byChannel(@RequestParam String channel) {
        // search deposits by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Deposit> byAccountId(@RequestParam String accountId) {
        // search deposits by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Deposit> byEffectiveDate(@RequestParam String effectiveDate) {
        // search deposits by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Deposit> byExternalId(@RequestParam String externalId) {
        // search deposits by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
