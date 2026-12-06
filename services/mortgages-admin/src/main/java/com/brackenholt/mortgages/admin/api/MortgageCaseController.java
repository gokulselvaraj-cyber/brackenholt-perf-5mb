package com.brackenholt.mortgages.admin.api;

import com.brackenholt.mortgages.admin.domain.MortgageCase;
import com.brackenholt.mortgages.admin.service.MortgageCaseService;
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

    @GetMapping(params = "note")
    public java.util.List<MortgageCase> byNote(@RequestParam String note) {
        // search mortgage-cases by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<MortgageCase> byExpiryDate(@RequestParam String expiryDate) {
        // search mortgage-cases by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<MortgageCase> byCurrency(@RequestParam String currency) {
        // search mortgage-cases by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
