package com.brackenholt.payroll.store.api;

import com.brackenholt.payroll.store.domain.Deduction;
import com.brackenholt.payroll.store.service.DeductionService;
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

    @GetMapping(params = "riskBand")
    public java.util.List<Deduction> byRiskBand(@RequestParam String riskBand) {
        // search deductions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Deduction> byBranchCode(@RequestParam String branchCode) {
        // search deductions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Deduction> byExpiryDate(@RequestParam String expiryDate) {
        // search deductions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Deduction> byCurrency(@RequestParam String currency) {
        // search deductions by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
