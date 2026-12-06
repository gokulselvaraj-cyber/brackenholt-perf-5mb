package com.brackenholt.reconciliation.jobs.api;

import com.brackenholt.reconciliation.jobs.domain.ReconBreak;
import com.brackenholt.reconciliation.jobs.service.ReconBreakService;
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

    @GetMapping(params = "channel")
    public java.util.List<ReconBreak> byChannel(@RequestParam String channel) {
        // search recon-breaks by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<ReconBreak> byExpiryDate(@RequestParam String expiryDate) {
        // search recon-breaks by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<ReconBreak> byBranchCode(@RequestParam String branchCode) {
        // search recon-breaks by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
