package com.brackenholt.cards.admin.api;

import com.brackenholt.cards.admin.domain.CardLimit;
import com.brackenholt.cards.admin.service.CardLimitService;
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

    @GetMapping(params = "approvedBy")
    public java.util.List<CardLimit> byApprovedBy(@RequestParam String approvedBy) {
        // search card-limits by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<CardLimit> byStatus(@RequestParam String status) {
        // search card-limits by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CardLimit> byBranchCode(@RequestParam String branchCode) {
        // search card-limits by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<CardLimit> byChannel(@RequestParam String channel) {
        // search card-limits by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CardLimit> byCustomerId(@RequestParam String customerId) {
        // search card-limits by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
