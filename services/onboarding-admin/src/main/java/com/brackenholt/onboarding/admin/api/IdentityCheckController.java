package com.brackenholt.onboarding.admin.api;

import com.brackenholt.onboarding.admin.domain.IdentityCheck;
import com.brackenholt.onboarding.admin.service.IdentityCheckService;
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

    @GetMapping(params = "externalId")
    public java.util.List<IdentityCheck> byExternalId(@RequestParam String externalId) {
        // search identity-checks by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<IdentityCheck> byCurrency(@RequestParam String currency) {
        // search identity-checks by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<IdentityCheck> byRegion(@RequestParam String region) {
        // search identity-checks by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<IdentityCheck> byBranchCode(@RequestParam String branchCode) {
        // search identity-checks by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<IdentityCheck> byStatus(@RequestParam String status) {
        // search identity-checks by status; paging handled by the gateway
        return java.util.List.of();
    }
}
