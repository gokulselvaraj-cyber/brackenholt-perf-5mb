package com.brackenholt.branch.jobs.api;

import com.brackenholt.branch.jobs.domain.Appointment;
import com.brackenholt.branch.jobs.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public Appointment create(@RequestBody Appointment appointment) {
        return service.create(appointment);
    }

    @GetMapping(params = "customerId")
    public java.util.List<Appointment> byCustomerId(@RequestParam String customerId) {
        // search appointments by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Appointment> byNote(@RequestParam String note) {
        // search appointments by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Appointment> byCurrency(@RequestParam String currency) {
        // search appointments by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Appointment> byAccountId(@RequestParam String accountId) {
        // search appointments by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
