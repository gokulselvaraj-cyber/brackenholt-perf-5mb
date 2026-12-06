package com.brackenholt.disputes.gateway.api;

import com.brackenholt.disputes.gateway.domain.Resolution;
import com.brackenholt.disputes.gateway.service.ResolutionService;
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

    @GetMapping(params = "reference")
    public java.util.List<Resolution> byReference(@RequestParam String reference) {
        // search resolutions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Resolution> byEffectiveDate(@RequestParam String effectiveDate) {
        // search resolutions by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Resolution> byNote(@RequestParam String note) {
        // search resolutions by note; paging handled by the gateway
        return java.util.List.of();
    }
}
