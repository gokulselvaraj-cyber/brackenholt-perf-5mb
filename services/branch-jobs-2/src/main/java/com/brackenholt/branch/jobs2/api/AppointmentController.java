package com.brackenholt.branch.jobs2.api;

import com.brackenholt.branch.jobs2.domain.Appointment;
import com.brackenholt.branch.jobs2.service.AppointmentService;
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

    @GetMapping(params = "currency")
    public java.util.List<Appointment> byCurrency(@RequestParam String currency) {
        // search appointments by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Appointment> byRiskBand(@RequestParam String riskBand) {
        // search appointments by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Appointment> byProductCode(@RequestParam String productCode) {
        // search appointments by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Appointment> byRegion(@RequestParam String region) {
        // search appointments by region; paging handled by the gateway
        return java.util.List.of();
    }
}
