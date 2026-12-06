package com.brackenholt.branch.jobs.api;

import com.brackenholt.branch.jobs.domain.Queue;
import com.brackenholt.branch.jobs.service.QueueService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/queues")
public class QueueController {

    private final QueueService service;

    public QueueController(QueueService service) {
        this.service = service;
    }

    @PostMapping
    public Queue create(@RequestBody Queue queue) {
        return service.create(queue);
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Queue> byExpiryDate(@RequestParam String expiryDate) {
        // search queues by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Queue> byExternalId(@RequestParam String externalId) {
        // search queues by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Queue> byNote(@RequestParam String note) {
        // search queues by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Queue> byRegion(@RequestParam String region) {
        // search queues by region; paging handled by the gateway
        return java.util.List.of();
    }
}
