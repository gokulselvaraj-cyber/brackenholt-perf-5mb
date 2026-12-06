package com.brackenholt.documents.admin.api;

import com.brackenholt.documents.admin.domain.Signature;
import com.brackenholt.documents.admin.service.SignatureService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/signatures")
public class SignatureController {

    private final SignatureService service;

    public SignatureController(SignatureService service) {
        this.service = service;
    }

    @PostMapping
    public Signature create(@RequestBody Signature signature) {
        return service.create(signature);
    }

    @GetMapping(params = "note")
    public java.util.List<Signature> byNote(@RequestParam String note) {
        // search signatures by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Signature> byDueDate(@RequestParam String dueDate) {
        // search signatures by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Signature> byChannel(@RequestParam String channel) {
        // search signatures by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Signature> byCustomerId(@RequestParam String customerId) {
        // search signatures by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Signature> byRegion(@RequestParam String region) {
        // search signatures by region; paging handled by the gateway
        return java.util.List.of();
    }
}
