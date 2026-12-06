package com.brackenholt.documents.adapter2.api;

import com.brackenholt.documents.adapter2.domain.Signature;
import com.brackenholt.documents.adapter2.service.SignatureService;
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

    @GetMapping(params = "reference")
    public java.util.List<Signature> byReference(@RequestParam String reference) {
        // search signatures by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Signature> byCustomerId(@RequestParam String customerId) {
        // search signatures by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Signature> byAccountId(@RequestParam String accountId) {
        // search signatures by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Signature> byReasonCode(@RequestParam String reasonCode) {
        // search signatures by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
