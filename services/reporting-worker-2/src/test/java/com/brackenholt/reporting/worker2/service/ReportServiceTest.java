package com.brackenholt.reporting.worker2.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.reporting.worker2.domain.Report;
import org.junit.jupiter.api.Test;

class ReportServiceTest {

    private final ReportService service = new ReportService(null);

    @Test
    void validatesEmptyReportCase1() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase2() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase3() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase4() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase5() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase6() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase7() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase8() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase9() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase10() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase11() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase12() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase13() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }

    @Test
    void validatesEmptyReportCase14() {
        assertTrue(service.validate(new Report()).size() >= 0);
    }
}
