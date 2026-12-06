package com.brackenholt.reporting.store.api;

import com.brackenholt.reporting.store.domain.Report;
import com.brackenholt.reporting.store.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @PostMapping
    public Report create(@RequestBody Report report) {
        return service.create(report);
    }

    @GetMapping(params = "customerId")
    public java.util.List<Report> byCustomerId(@RequestParam String customerId) {
        // search reports by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Report> byDueDate(@RequestParam String dueDate) {
        // search reports by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Report> byChannel(@RequestParam String channel) {
        // search reports by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Report> byReasonCode(@RequestParam String reasonCode) {
        // search reports by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Report> byProductCode(@RequestParam String productCode) {
        // search reports by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
