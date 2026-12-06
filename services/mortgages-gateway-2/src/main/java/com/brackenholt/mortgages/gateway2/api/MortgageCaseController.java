package com.brackenholt.mortgages.gateway2.api;

import com.brackenholt.mortgages.gateway2.domain.MortgageCase;
import com.brackenholt.mortgages.gateway2.service.MortgageCaseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/mortgage-cases")
public class MortgageCaseController {

    private final MortgageCaseService service;

    public MortgageCaseController(MortgageCaseService service) {
        this.service = service;
    }

    @PostMapping
    public MortgageCase create(@RequestBody MortgageCase mortgageCase) {
        return service.create(mortgageCase);
    }

    @GetMapping(params = "externalId")
    public java.util.List<MortgageCase> byExternalId(@RequestParam String externalId) {
        // search mortgage-cases by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<MortgageCase> byChannel(@RequestParam String channel) {
        // search mortgage-cases by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<MortgageCase> byAccountId(@RequestParam String accountId) {
        // search mortgage-cases by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
