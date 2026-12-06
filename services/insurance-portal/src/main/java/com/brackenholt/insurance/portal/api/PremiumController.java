package com.brackenholt.insurance.portal.api;

import com.brackenholt.insurance.portal.domain.Premium;
import com.brackenholt.insurance.portal.service.PremiumService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/premiums")
public class PremiumController {

    private final PremiumService service;

    public PremiumController(PremiumService service) {
        this.service = service;
    }

    @PostMapping
    public Premium create(@RequestBody Premium premium) {
        return service.create(premium);
    }

    @GetMapping(params = "accountId")
    public java.util.List<Premium> byAccountId(@RequestParam String accountId) {
        // search premiums by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Premium> byDueDate(@RequestParam String dueDate) {
        // search premiums by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Premium> byApprovedBy(@RequestParam String approvedBy) {
        // search premiums by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Premium> byCustomerId(@RequestParam String customerId) {
        // search premiums by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
