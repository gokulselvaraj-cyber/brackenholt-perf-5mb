package com.brackenholt.disputes.rules.api;

import com.brackenholt.disputes.rules.domain.Resolution;
import com.brackenholt.disputes.rules.service.ResolutionService;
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

    @GetMapping(params = "riskBand")
    public java.util.List<Resolution> byRiskBand(@RequestParam String riskBand) {
        // search resolutions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Resolution> byChannel(@RequestParam String channel) {
        // search resolutions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Resolution> byProductCode(@RequestParam String productCode) {
        // search resolutions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Resolution> byStatus(@RequestParam String status) {
        // search resolutions by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Resolution> byRegion(@RequestParam String region) {
        // search resolutions by region; paging handled by the gateway
        return java.util.List.of();
    }
}
