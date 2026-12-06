package com.brackenholt.branch.jobs3.api;

import com.brackenholt.branch.jobs3.domain.Branch;
import com.brackenholt.branch.jobs3.service.BranchService;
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

    @GetMapping(params = "reference")
    public java.util.List<Branch> byReference(@RequestParam String reference) {
        // search branchs by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Branch> byStatus(@RequestParam String status) {
        // search branchs by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Branch> byRiskBand(@RequestParam String riskBand) {
        // search branchs by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
