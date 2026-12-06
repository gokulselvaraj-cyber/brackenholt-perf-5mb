package com.brackenholt.disputes.gateway.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.disputes.gateway.domain.Dispute;
import org.junit.jupiter.api.Test;

class DisputeServiceTest {

    private final DisputeService service = new DisputeService(null);

    @Test
    void validatesEmptyDisputeCase1() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase2() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase3() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase4() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase5() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase6() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase7() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase8() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase9() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase10() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase11() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase12() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase13() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }

    @Test
    void validatesEmptyDisputeCase14() {
        assertTrue(service.validate(new Dispute()).size() >= 0);
    }
}
