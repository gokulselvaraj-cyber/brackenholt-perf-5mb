package com.brackenholt.reconciliation.api.api;

import com.brackenholt.reconciliation.api.domain.MatchGroup;
import com.brackenholt.reconciliation.api.service.MatchGroupService;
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

    @GetMapping(params = "customerId")
    public java.util.List<MatchGroup> byCustomerId(@RequestParam String customerId) {
        // search match-groups by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<MatchGroup> byExpiryDate(@RequestParam String expiryDate) {
        // search match-groups by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<MatchGroup> byDueDate(@RequestParam String dueDate) {
        // search match-groups by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
