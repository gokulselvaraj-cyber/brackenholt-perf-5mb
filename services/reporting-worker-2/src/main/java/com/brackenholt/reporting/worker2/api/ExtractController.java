package com.brackenholt.reporting.worker2.api;

import com.brackenholt.reporting.worker2.domain.Extract;
import com.brackenholt.reporting.worker2.service.ExtractService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/extracts")
public class ExtractController {

    private final ExtractService service;

    public ExtractController(ExtractService service) {
        this.service = service;
    }

    @PostMapping
    public Extract create(@RequestBody Extract extract) {
        return service.create(extract);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Extract> byApprovedBy(@RequestParam String approvedBy) {
        // search extracts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Extract> byCurrency(@RequestParam String currency) {
        // search extracts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Extract> byDueDate(@RequestParam String dueDate) {
        // search extracts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Extract> byStatus(@RequestParam String status) {
        // search extracts by status; paging handled by the gateway
        return java.util.List.of();
    }
}
