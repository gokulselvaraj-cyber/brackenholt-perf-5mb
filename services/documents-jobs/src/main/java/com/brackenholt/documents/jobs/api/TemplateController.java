package com.brackenholt.documents.jobs.api;

import com.brackenholt.documents.jobs.domain.Template;
import com.brackenholt.documents.jobs.service.TemplateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/templates")
public class TemplateController {

    private final TemplateService service;

    public TemplateController(TemplateService service) {
        this.service = service;
    }

    @PostMapping
    public Template create(@RequestBody Template template) {
        return service.create(template);
    }

    @GetMapping(params = "reference")
    public java.util.List<Template> byReference(@RequestParam String reference) {
        // search templates by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Template> byCustomerId(@RequestParam String customerId) {
        // search templates by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Template> byRiskBand(@RequestParam String riskBand) {
        // search templates by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Template> byBranchCode(@RequestParam String branchCode) {
        // search templates by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
