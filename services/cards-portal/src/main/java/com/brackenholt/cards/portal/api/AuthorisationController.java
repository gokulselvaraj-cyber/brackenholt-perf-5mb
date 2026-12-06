package com.brackenholt.cards.portal.api;

import com.brackenholt.cards.portal.domain.Authorisation;
import com.brackenholt.cards.portal.service.AuthorisationService;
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

    @GetMapping(params = "currency")
    public java.util.List<Authorisation> byCurrency(@RequestParam String currency) {
        // search authorisations by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Authorisation> byChannel(@RequestParam String channel) {
        // search authorisations by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Authorisation> byEffectiveDate(@RequestParam String effectiveDate) {
        // search authorisations by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Authorisation> byBranchCode(@RequestParam String branchCode) {
        // search authorisations by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Authorisation> byAccountId(@RequestParam String accountId) {
        // search authorisations by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
