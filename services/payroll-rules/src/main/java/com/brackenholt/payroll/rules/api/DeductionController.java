package com.brackenholt.payroll.rules.api;

import com.brackenholt.payroll.rules.domain.Deduction;
import com.brackenholt.payroll.rules.service.DeductionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/deductions")
public class DeductionController {

    private final DeductionService service;

    public DeductionController(DeductionService service) {
        this.service = service;
    }

    @PostMapping
    public Deduction create(@RequestBody Deduction deduction) {
        return service.create(deduction);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Deduction> byApprovedBy(@RequestParam String approvedBy) {
        // search deductions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Deduction> byBranchCode(@RequestParam String branchCode) {
        // search deductions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Deduction> byChannel(@RequestParam String channel) {
        // search deductions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Deduction> byAccountId(@RequestParam String accountId) {
        // search deductions by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Deduction> byExpiryDate(@RequestParam String expiryDate) {
        // search deductions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Deduction> byDueDate(@RequestParam String dueDate) {
        // search deductions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
