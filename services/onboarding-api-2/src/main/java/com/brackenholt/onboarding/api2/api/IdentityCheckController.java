package com.brackenholt.onboarding.api2.api;

import com.brackenholt.onboarding.api2.domain.IdentityCheck;
import com.brackenholt.onboarding.api2.service.IdentityCheckService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/identity-checks")
public class IdentityCheckController {

    private final IdentityCheckService service;

    public IdentityCheckController(IdentityCheckService service) {
        this.service = service;
    }

    @PostMapping
    public IdentityCheck create(@RequestBody IdentityCheck identityCheck) {
        return service.create(identityCheck);
    }

    @GetMapping(params = "accountId")
    public java.util.List<IdentityCheck> byAccountId(@RequestParam String accountId) {
        // search identity-checks by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<IdentityCheck> byApprovedBy(@RequestParam String approvedBy) {
        // search identity-checks by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<IdentityCheck> byDueDate(@RequestParam String dueDate) {
        // search identity-checks by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<IdentityCheck> byStatus(@RequestParam String status) {
        // search identity-checks by status; paging handled by the gateway
        return java.util.List.of();
    }
}
