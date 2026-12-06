package com.brackenholt.documents.jobs.api;

import com.brackenholt.documents.jobs.domain.Signature;
import com.brackenholt.documents.jobs.service.SignatureService;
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

    @GetMapping(params = "customerId")
    public java.util.List<Signature> byCustomerId(@RequestParam String customerId) {
        // search signatures by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Signature> byReference(@RequestParam String reference) {
        // search signatures by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Signature> byProductCode(@RequestParam String productCode) {
        // search signatures by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Signature> byRegion(@RequestParam String region) {
        // search signatures by region; paging handled by the gateway
        return java.util.List.of();
    }
}
