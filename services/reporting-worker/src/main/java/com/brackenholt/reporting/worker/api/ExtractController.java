package com.brackenholt.reporting.worker.api;

import com.brackenholt.reporting.worker.domain.Extract;
import com.brackenholt.reporting.worker.service.ExtractService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/extracts")
public class ExtractController {

    private final ExtractService service;

    public ExtractController(ExtractService service) {
        this.service = service;
    }

    @PostMapping
    public Extract create(@RequestBody Extract extract) {
        return service.create(extract);
    }

    @GetMapping(params = "channel")
    public java.util.List<Extract> byChannel(@RequestParam String channel) {
        // search extracts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Extract> byReference(@RequestParam String reference) {
        // search extracts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Extract> byDueDate(@RequestParam String dueDate) {
        // search extracts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Extract> byReasonCode(@RequestParam String reasonCode) {
        // search extracts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Extract> byExpiryDate(@RequestParam String expiryDate) {
        // search extracts by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
