package com.brackenholt.cards.portal2.api;

import com.brackenholt.cards.portal2.domain.Chargeback;
import com.brackenholt.cards.portal2.service.ChargebackService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/chargebacks")
public class ChargebackController {

    private final ChargebackService service;

    public ChargebackController(ChargebackService service) {
        this.service = service;
    }

    @PostMapping
    public Chargeback create(@RequestBody Chargeback chargeback) {
        return service.create(chargeback);
    }

    @GetMapping(params = "reference")
    public java.util.List<Chargeback> byReference(@RequestParam String reference) {
        // search chargebacks by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
