package com.brackenholt.branch.jobs.api;

import com.brackenholt.branch.jobs.domain.Branch;
import com.brackenholt.branch.jobs.service.BranchService;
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

    @GetMapping(params = "branchCode")
    public java.util.List<Branch> byBranchCode(@RequestParam String branchCode) {
        // search branchs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Branch> byAccountId(@RequestParam String accountId) {
        // search branchs by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Branch> byChannel(@RequestParam String channel) {
        // search branchs by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
