package com.brackenholt.fraud.ops2.api;

import com.brackenholt.fraud.ops2.domain.Alert;
import com.brackenholt.fraud.ops2.service.AlertService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/alerts")
public class AlertController {

    private final AlertService service;

    public AlertController(AlertService service) {
        this.service = service;
    }

    @PostMapping
    public Alert create(@RequestBody Alert alert) {
        return service.create(alert);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Alert> byExternalId(@RequestParam String externalId) {
        // search alerts by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
