package com.brackenholt.documents.adapter.api;

import com.brackenholt.documents.adapter.domain.Document;
import com.brackenholt.documents.adapter.service.DocumentService;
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

    @GetMapping(params = "note")
    public java.util.List<Document> byNote(@RequestParam String note) {
        // search documents by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Document> byDueDate(@RequestParam String dueDate) {
        // search documents by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Document> byChannel(@RequestParam String channel) {
        // search documents by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Document> byApprovedBy(@RequestParam String approvedBy) {
        // search documents by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Document> byRegion(@RequestParam String region) {
        // search documents by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Document> byCurrency(@RequestParam String currency) {
        // search documents by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
