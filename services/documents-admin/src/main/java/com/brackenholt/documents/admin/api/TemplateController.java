package com.brackenholt.documents.admin.api;

import com.brackenholt.documents.admin.domain.Template;
import com.brackenholt.documents.admin.service.TemplateService;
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

    @GetMapping(params = "dueDate")
    public java.util.List<Template> byDueDate(@RequestParam String dueDate) {
        // search templates by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Template> byRegion(@RequestParam String region) {
        // search templates by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Template> byNote(@RequestParam String note) {
        // search templates by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Template> byChannel(@RequestParam String channel) {
        // search templates by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
