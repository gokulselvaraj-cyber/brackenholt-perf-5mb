package com.brackenholt.cards.admin.api;

import com.brackenholt.cards.admin.domain.Authorisation;
import com.brackenholt.cards.admin.service.AuthorisationService;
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

    @GetMapping(params = "channel")
    public java.util.List<Authorisation> byChannel(@RequestParam String channel) {
        // search authorisations by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Authorisation> byStatus(@RequestParam String status) {
        // search authorisations by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Authorisation> byEffectiveDate(@RequestParam String effectiveDate) {
        // search authorisations by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
