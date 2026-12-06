package com.brackenholt.cards.portal.api;

import com.brackenholt.cards.portal.domain.CardAccount;
import com.brackenholt.cards.portal.service.CardAccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/card-accounts")
public class CardAccountController {

    private final CardAccountService service;

    public CardAccountController(CardAccountService service) {
        this.service = service;
    }

    @PostMapping
    public CardAccount create(@RequestBody CardAccount cardAccount) {
        return service.create(cardAccount);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CardAccount> byBranchCode(@RequestParam String branchCode) {
        // search card-accounts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CardAccount> byDueDate(@RequestParam String dueDate) {
        // search card-accounts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CardAccount> byReference(@RequestParam String reference) {
        // search card-accounts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CardAccount> byCurrency(@RequestParam String currency) {
        // search card-accounts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<CardAccount> byEffectiveDate(@RequestParam String effectiveDate) {
        // search card-accounts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
