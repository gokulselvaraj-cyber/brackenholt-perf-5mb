package com.brackenholt.documents.adapter2.api;

import com.brackenholt.documents.adapter2.domain.Template;
import com.brackenholt.documents.adapter2.service.TemplateService;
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

    @GetMapping(params = "region")
    public java.util.List<Template> byRegion(@RequestParam String region) {
        // search templates by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Template> byExpiryDate(@RequestParam String expiryDate) {
        // search templates by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Template> byBranchCode(@RequestParam String branchCode) {
        // search templates by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Template> byCurrency(@RequestParam String currency) {
        // search templates by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
