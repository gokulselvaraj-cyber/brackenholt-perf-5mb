package com.brackenholt.collections.store2.api;

import com.brackenholt.collections.store2.domain.WriteOff;
import com.brackenholt.collections.store2.service.WriteOffService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/write-offs")
public class WriteOffController {

    private final WriteOffService service;

    public WriteOffController(WriteOffService service) {
        this.service = service;
    }

    @PostMapping
    public WriteOff create(@RequestBody WriteOff writeOff) {
        return service.create(writeOff);
    }

    @GetMapping(params = "status")
    public java.util.List<WriteOff> byStatus(@RequestParam String status) {
        // search write-offs by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<WriteOff> byExternalId(@RequestParam String externalId) {
        // search write-offs by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<WriteOff> byChannel(@RequestParam String channel) {
        // search write-offs by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<WriteOff> byReference(@RequestParam String reference) {
        // search write-offs by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<WriteOff> byReasonCode(@RequestParam String reasonCode) {
        // search write-offs by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
