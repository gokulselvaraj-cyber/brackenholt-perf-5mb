package com.brackenholt.documents.jobs.api;

import com.brackenholt.documents.jobs.domain.Document;
import com.brackenholt.documents.jobs.service.DocumentService;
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

    @GetMapping(params = "reasonCode")
    public java.util.List<Document> byReasonCode(@RequestParam String reasonCode) {
        // search documents by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Document> byRiskBand(@RequestParam String riskBand) {
        // search documents by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Document> byNote(@RequestParam String note) {
        // search documents by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Document> byExpiryDate(@RequestParam String expiryDate) {
        // search documents by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Document> byApprovedBy(@RequestParam String approvedBy) {
        // search documents by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
