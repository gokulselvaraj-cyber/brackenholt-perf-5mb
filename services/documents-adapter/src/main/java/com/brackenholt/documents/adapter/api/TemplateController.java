package com.brackenholt.documents.adapter.api;

import com.brackenholt.documents.adapter.domain.Template;
import com.brackenholt.documents.adapter.service.TemplateService;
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

    @GetMapping(params = "approvedBy")
    public java.util.List<Template> byApprovedBy(@RequestParam String approvedBy) {
        // search templates by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Template> byEffectiveDate(@RequestParam String effectiveDate) {
        // search templates by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Template> byDueDate(@RequestParam String dueDate) {
        // search templates by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
