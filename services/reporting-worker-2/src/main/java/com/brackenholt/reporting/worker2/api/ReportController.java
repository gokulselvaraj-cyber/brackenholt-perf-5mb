package com.brackenholt.reporting.worker2.api;

import com.brackenholt.reporting.worker2.domain.Report;
import com.brackenholt.reporting.worker2.service.ReportService;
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

    @GetMapping(params = "accountId")
    public java.util.List<Report> byAccountId(@RequestParam String accountId) {
        // search reports by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Report> byBranchCode(@RequestParam String branchCode) {
        // search reports by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Report> byReasonCode(@RequestParam String reasonCode) {
        // search reports by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Report> byReference(@RequestParam String reference) {
        // search reports by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Report> byExpiryDate(@RequestParam String expiryDate) {
        // search reports by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Report> byNote(@RequestParam String note) {
        // search reports by note; paging handled by the gateway
        return java.util.List.of();
    }
}
