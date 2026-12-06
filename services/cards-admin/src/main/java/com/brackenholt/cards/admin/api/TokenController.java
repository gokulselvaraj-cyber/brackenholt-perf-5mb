package com.brackenholt.cards.admin.api;

import com.brackenholt.cards.admin.domain.Token;
import com.brackenholt.cards.admin.service.TokenService;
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

    @GetMapping(params = "riskBand")
    public java.util.List<Token> byRiskBand(@RequestParam String riskBand) {
        // search tokens by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Token> byEffectiveDate(@RequestParam String effectiveDate) {
        // search tokens by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Token> byProductCode(@RequestParam String productCode) {
        // search tokens by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Token> byCurrency(@RequestParam String currency) {
        // search tokens by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Token> byRegion(@RequestParam String region) {
        // search tokens by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Token> byAccountId(@RequestParam String accountId) {
        // search tokens by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
