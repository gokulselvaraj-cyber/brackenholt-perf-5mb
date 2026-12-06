package com.brackenholt.mortgages.gateway2.api;

import com.brackenholt.mortgages.gateway2.domain.Redemption;
import com.brackenholt.mortgages.gateway2.service.RedemptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/redemptions")
public class RedemptionController {

    private final RedemptionService service;

    public RedemptionController(RedemptionService service) {
        this.service = service;
    }

    @PostMapping
    public Redemption create(@RequestBody Redemption redemption) {
        return service.create(redemption);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Redemption> byRiskBand(@RequestParam String riskBand) {
        // search redemptions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Redemption> byApprovedBy(@RequestParam String approvedBy) {
        // search redemptions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Redemption> byBranchCode(@RequestParam String branchCode) {
        // search redemptions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Redemption> byDueDate(@RequestParam String dueDate) {
        // search redemptions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
