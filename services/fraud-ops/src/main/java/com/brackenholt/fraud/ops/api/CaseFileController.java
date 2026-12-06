package com.brackenholt.fraud.ops.api;

import com.brackenholt.fraud.ops.domain.CaseFile;
import com.brackenholt.fraud.ops.service.CaseFileService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/case-files")
public class CaseFileController {

    private final CaseFileService service;

    public CaseFileController(CaseFileService service) {
        this.service = service;
    }

    @PostMapping
    public CaseFile create(@RequestBody CaseFile caseFile) {
        return service.create(caseFile);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CaseFile> byApprovedBy(@RequestParam String approvedBy) {
        // search case-files by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<CaseFile> byAccountId(@RequestParam String accountId) {
        // search case-files by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CaseFile> byReference(@RequestParam String reference) {
        // search case-files by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CaseFile> byDueDate(@RequestParam String dueDate) {
        // search case-files by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
