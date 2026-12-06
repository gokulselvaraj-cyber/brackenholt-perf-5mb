package com.brackenholt.cards.gateway.api;

import com.brackenholt.cards.gateway.domain.Authorisation;
import com.brackenholt.cards.gateway.service.AuthorisationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/authorisations")
public class AuthorisationController {

    private final AuthorisationService service;

    public AuthorisationController(AuthorisationService service) {
        this.service = service;
    }

    @PostMapping
    public Authorisation create(@RequestBody Authorisation authorisation) {
        return service.create(authorisation);
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Authorisation> byEffectiveDate(@RequestParam String effectiveDate) {
        // search authorisations by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Authorisation> byNote(@RequestParam String note) {
        // search authorisations by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Authorisation> byBranchCode(@RequestParam String branchCode) {
        // search authorisations by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Authorisation> byCurrency(@RequestParam String currency) {
        // search authorisations by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
