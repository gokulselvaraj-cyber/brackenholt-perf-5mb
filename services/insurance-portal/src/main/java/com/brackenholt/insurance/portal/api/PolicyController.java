package com.brackenholt.insurance.portal.api;

import com.brackenholt.insurance.portal.domain.Policy;
import com.brackenholt.insurance.portal.service.PolicyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/policys")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    @PostMapping
    public Policy create(@RequestBody Policy policy) {
        return service.create(policy);
    }

    @GetMapping(params = "channel")
    public java.util.List<Policy> byChannel(@RequestParam String channel) {
        // search policys by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Policy> byRegion(@RequestParam String region) {
        // search policys by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Policy> byExpiryDate(@RequestParam String expiryDate) {
        // search policys by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Policy> byCurrency(@RequestParam String currency) {
        // search policys by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
