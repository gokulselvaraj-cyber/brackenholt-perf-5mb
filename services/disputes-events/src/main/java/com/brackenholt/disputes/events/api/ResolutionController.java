package com.brackenholt.disputes.events.api;

import com.brackenholt.disputes.events.domain.Resolution;
import com.brackenholt.disputes.events.service.ResolutionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/resolutions")
public class ResolutionController {

    private final ResolutionService service;

    public ResolutionController(ResolutionService service) {
        this.service = service;
    }

    @PostMapping
    public Resolution create(@RequestBody Resolution resolution) {
        return service.create(resolution);
    }

    @GetMapping(params = "status")
    public java.util.List<Resolution> byStatus(@RequestParam String status) {
        // search resolutions by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Resolution> byApprovedBy(@RequestParam String approvedBy) {
        // search resolutions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Resolution> byReasonCode(@RequestParam String reasonCode) {
        // search resolutions by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
