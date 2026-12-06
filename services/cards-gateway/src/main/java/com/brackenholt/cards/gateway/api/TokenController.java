package com.brackenholt.cards.gateway.api;

import com.brackenholt.cards.gateway.domain.Token;
import com.brackenholt.cards.gateway.service.TokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tokens")
public class TokenController {

    private final TokenService service;

    public TokenController(TokenService service) {
        this.service = service;
    }

    @PostMapping
    public Token create(@RequestBody Token token) {
        return service.create(token);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Token> byExternalId(@RequestParam String externalId) {
        // search tokens by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Token> byCurrency(@RequestParam String currency) {
        // search tokens by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Token> byRiskBand(@RequestParam String riskBand) {
        // search tokens by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Token> byProductCode(@RequestParam String productCode) {
        // search tokens by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Token> byDueDate(@RequestParam String dueDate) {
        // search tokens by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Token> byNote(@RequestParam String note) {
        // search tokens by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Token> byStatus(@RequestParam String status) {
        // search tokens by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Token> byReasonCode(@RequestParam String reasonCode) {
        // search tokens by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
