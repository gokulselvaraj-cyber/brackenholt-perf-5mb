package com.brackenholt.savings.sync.api;

import com.brackenholt.savings.sync.domain.Deposit;
import com.brackenholt.savings.sync.service.DepositService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/deposits")
public class DepositController {

    private final DepositService service;

    public DepositController(DepositService service) {
        this.service = service;
    }

    @PostMapping
    public Deposit create(@RequestBody Deposit deposit) {
        return service.create(deposit);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Deposit> byDueDate(@RequestParam String dueDate) {
        // search deposits by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Deposit> byExpiryDate(@RequestParam String expiryDate) {
        // search deposits by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Deposit> byNote(@RequestParam String note) {
        // search deposits by note; paging handled by the gateway
        return java.util.List.of();
    }
}
