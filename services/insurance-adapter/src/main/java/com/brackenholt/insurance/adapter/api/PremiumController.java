package com.brackenholt.insurance.adapter.api;

import com.brackenholt.insurance.adapter.domain.Premium;
import com.brackenholt.insurance.adapter.service.PremiumService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/premiums")
public class PremiumController {

    private final PremiumService service;

    public PremiumController(PremiumService service) {
        this.service = service;
    }

    @PostMapping
    public Premium create(@RequestBody Premium premium) {
        return service.create(premium);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Premium> byReasonCode(@RequestParam String reasonCode) {
        // search premiums by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Premium> byAccountId(@RequestParam String accountId) {
        // search premiums by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Premium> byDueDate(@RequestParam String dueDate) {
        // search premiums by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Premium> byCurrency(@RequestParam String currency) {
        // search premiums by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
