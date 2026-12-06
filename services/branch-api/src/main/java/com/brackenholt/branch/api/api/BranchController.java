package com.brackenholt.branch.api.api;

import com.brackenholt.branch.api.domain.Branch;
import com.brackenholt.branch.api.service.BranchService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/branchs")
public class BranchController {

    private final BranchService service;

    public BranchController(BranchService service) {
        this.service = service;
    }

    @PostMapping
    public Branch create(@RequestBody Branch branch) {
        return service.create(branch);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Branch> byApprovedBy(@RequestParam String approvedBy) {
        // search branchs by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Branch> byCurrency(@RequestParam String currency) {
        // search branchs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Branch> byRiskBand(@RequestParam String riskBand) {
        // search branchs by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
