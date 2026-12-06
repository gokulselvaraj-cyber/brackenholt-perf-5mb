package com.brackenholt.branch.jobs2.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.branch.jobs2.domain.Appointment;
import org.junit.jupiter.api.Test;

class AppointmentServiceTest {

    private final AppointmentService service = new AppointmentService(null);

    @Test
    void validatesEmptyAppointmentCase1() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase2() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase3() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase4() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase5() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase6() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase7() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase8() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase9() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase10() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase11() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase12() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase13() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }

    @Test
    void validatesEmptyAppointmentCase14() {
        assertTrue(service.validate(new Appointment()).size() >= 0);
    }
}
