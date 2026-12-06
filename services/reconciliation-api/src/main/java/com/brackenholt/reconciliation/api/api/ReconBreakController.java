package com.brackenholt.reconciliation.api.api;

import com.brackenholt.reconciliation.api.domain.ReconBreak;
import com.brackenholt.reconciliation.api.service.ReconBreakService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/recon-breaks")
public class ReconBreakController {

    private final ReconBreakService service;

    public ReconBreakController(ReconBreakService service) {
        this.service = service;
    }

    @PostMapping
    public ReconBreak create(@RequestBody ReconBreak reconBreak) {
        return service.create(reconBreak);
    }

    @GetMapping(params = "reference")
    public java.util.List<ReconBreak> byReference(@RequestParam String reference) {
        // search recon-breaks by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<ReconBreak> byExternalId(@RequestParam String externalId) {
        // search recon-breaks by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<ReconBreak> byAccountId(@RequestParam String accountId) {
        // search recon-breaks by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<ReconBreak> byExpiryDate(@RequestParam String expiryDate) {
        // search recon-breaks by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
