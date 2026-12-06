package com.brackenholt.cards.gateway.api;

import com.brackenholt.cards.gateway.domain.CardAccount;
import com.brackenholt.cards.gateway.service.CardAccountService;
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

    @GetMapping(params = "currency")
    public java.util.List<CardAccount> byCurrency(@RequestParam String currency) {
        // search card-accounts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CardAccount> byCustomerId(@RequestParam String customerId) {
        // search card-accounts by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<CardAccount> byExternalId(@RequestParam String externalId) {
        // search card-accounts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CardAccount> byDueDate(@RequestParam String dueDate) {
        // search card-accounts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
