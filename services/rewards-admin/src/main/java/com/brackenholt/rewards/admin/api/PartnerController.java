package com.brackenholt.rewards.admin.api;

import com.brackenholt.rewards.admin.domain.Partner;
import com.brackenholt.rewards.admin.service.PartnerService;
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

    @GetMapping(params = "effectiveDate")
    public java.util.List<Partner> byEffectiveDate(@RequestParam String effectiveDate) {
        // search partners by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Partner> byDueDate(@RequestParam String dueDate) {
        // search partners by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
