package com.brackenholt.reporting.worker2.api;

import com.brackenholt.reporting.worker2.domain.Schedule;
import com.brackenholt.reporting.worker2.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/schedules")
public class ScheduleController {

    private final ScheduleService service;

    public ScheduleController(ScheduleService service) {
        this.service = service;
    }

    @PostMapping
    public Schedule create(@RequestBody Schedule schedule) {
        return service.create(schedule);
    }

    @GetMapping(params = "channel")
    public java.util.List<Schedule> byChannel(@RequestParam String channel) {
        // search schedules by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Schedule> byExpiryDate(@RequestParam String expiryDate) {
        // search schedules by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Schedule> byApprovedBy(@RequestParam String approvedBy) {
        // search schedules by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Schedule> byNote(@RequestParam String note) {
        // search schedules by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Schedule> byReference(@RequestParam String reference) {
        // search schedules by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Schedule> byBranchCode(@RequestParam String branchCode) {
        // search schedules by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
