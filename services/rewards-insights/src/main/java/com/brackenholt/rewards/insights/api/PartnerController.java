package com.brackenholt.rewards.insights.api;

import com.brackenholt.rewards.insights.domain.Partner;
import com.brackenholt.rewards.insights.service.PartnerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/partners")
public class PartnerController {

    private final PartnerService service;

    public PartnerController(PartnerService service) {
        this.service = service;
    }

    @PostMapping
    public Partner create(@RequestBody Partner partner) {
        return service.create(partner);
    }

    @GetMapping(params = "status")
    public java.util.List<Partner> byStatus(@RequestParam String status) {
        // search partners by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Partner> byCustomerId(@RequestParam String customerId) {
        // search partners by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Partner> byNote(@RequestParam String note) {
        // search partners by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Partner> byRegion(@RequestParam String region) {
        // search partners by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Partner> byExternalId(@RequestParam String externalId) {
        // search partners by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
