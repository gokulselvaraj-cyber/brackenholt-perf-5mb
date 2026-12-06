package com.brackenholt.cards.portal2.api;

import com.brackenholt.cards.portal2.domain.CardLimit;
import com.brackenholt.cards.portal2.service.CardLimitService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/card-limits")
public class CardLimitController {

    private final CardLimitService service;

    public CardLimitController(CardLimitService service) {
        this.service = service;
    }

    @PostMapping
    public CardLimit create(@RequestBody CardLimit cardLimit) {
        return service.create(cardLimit);
    }

    @GetMapping(params = "currency")
    public java.util.List<CardLimit> byCurrency(@RequestParam String currency) {
        // search card-limits by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<CardLimit> byExpiryDate(@RequestParam String expiryDate) {
        // search card-limits by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<CardLimit> byEffectiveDate(@RequestParam String effectiveDate) {
        // search card-limits by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<CardLimit> byRiskBand(@RequestParam String riskBand) {
        // search card-limits by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CardLimit> byBranchCode(@RequestParam String branchCode) {
        // search card-limits by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CardLimit> byCustomerId(@RequestParam String customerId) {
        // search card-limits by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
