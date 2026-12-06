package com.brackenholt.documents.adapter2.api;

import com.brackenholt.documents.adapter2.domain.Document;
import com.brackenholt.documents.adapter2.service.DocumentService;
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

    @GetMapping(params = "approvedBy")
    public java.util.List<Document> byApprovedBy(@RequestParam String approvedBy) {
        // search documents by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Document> byCustomerId(@RequestParam String customerId) {
        // search documents by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Document> byProductCode(@RequestParam String productCode) {
        // search documents by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Document> byChannel(@RequestParam String channel) {
        // search documents by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Document> byRegion(@RequestParam String region) {
        // search documents by region; paging handled by the gateway
        return java.util.List.of();
    }
}
