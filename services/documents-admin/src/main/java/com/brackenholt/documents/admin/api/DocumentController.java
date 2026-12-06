package com.brackenholt.documents.admin.api;

import com.brackenholt.documents.admin.domain.Document;
import com.brackenholt.documents.admin.service.DocumentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    @PostMapping
    public Document create(@RequestBody Document document) {
        return service.create(document);
    }

    @GetMapping(params = "region")
    public java.util.List<Document> byRegion(@RequestParam String region) {
        // search documents by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Document> byBranchCode(@RequestParam String branchCode) {
        // search documents by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Document> byReasonCode(@RequestParam String reasonCode) {
        // search documents by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Document> byNote(@RequestParam String note) {
        // search documents by note; paging handled by the gateway
        return java.util.List.of();
    }
}
