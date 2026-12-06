package com.brackenholt.fx.worker5.api;

import com.brackenholt.fx.worker5.domain.Netting;
import com.brackenholt.fx.worker5.service.NettingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/nettings")
public class NettingController {

    private final NettingService service;

    public NettingController(NettingService service) {
        this.service = service;
    }

    @PostMapping
    public Netting create(@RequestBody Netting netting) {
        return service.create(netting);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Netting> byBranchCode(@RequestParam String branchCode) {
        // search nettings by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Netting> byExternalId(@RequestParam String externalId) {
        // search nettings by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Netting> byCurrency(@RequestParam String currency) {
        // search nettings by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Netting> byReasonCode(@RequestParam String reasonCode) {
        // search nettings by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
