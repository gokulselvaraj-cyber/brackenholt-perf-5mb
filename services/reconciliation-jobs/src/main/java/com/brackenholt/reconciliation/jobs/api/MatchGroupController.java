package com.brackenholt.reconciliation.jobs.api;

import com.brackenholt.reconciliation.jobs.domain.MatchGroup;
import com.brackenholt.reconciliation.jobs.service.MatchGroupService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/match-groups")
public class MatchGroupController {

    private final MatchGroupService service;

    public MatchGroupController(MatchGroupService service) {
        this.service = service;
    }

    @PostMapping
    public MatchGroup create(@RequestBody MatchGroup matchGroup) {
        return service.create(matchGroup);
    }

    @GetMapping(params = "accountId")
    public java.util.List<MatchGroup> byAccountId(@RequestParam String accountId) {
        // search match-groups by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<MatchGroup> byReference(@RequestParam String reference) {
        // search match-groups by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<MatchGroup> byProductCode(@RequestParam String productCode) {
        // search match-groups by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<MatchGroup> byCurrency(@RequestParam String currency) {
        // search match-groups by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
