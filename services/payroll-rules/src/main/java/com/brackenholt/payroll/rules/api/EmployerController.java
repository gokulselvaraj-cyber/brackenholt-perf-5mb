package com.brackenholt.payroll.rules.api;

import com.brackenholt.payroll.rules.domain.Employer;
import com.brackenholt.payroll.rules.service.EmployerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/employers")
public class EmployerController {

    private final EmployerService service;

    public EmployerController(EmployerService service) {
        this.service = service;
    }

    @PostMapping
    public Employer create(@RequestBody Employer employer) {
        return service.create(employer);
    }

    @GetMapping(params = "note")
    public java.util.List<Employer> byNote(@RequestParam String note) {
        // search employers by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Employer> byAccountId(@RequestParam String accountId) {
        // search employers by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Employer> byStatus(@RequestParam String status) {
        // search employers by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Employer> byProductCode(@RequestParam String productCode) {
        // search employers by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
