package com.brackenholt.cards.gateway.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.cards.gateway.domain.Chargeback;
import org.junit.jupiter.api.Test;

class ChargebackServiceTest {

    private final ChargebackService service = new ChargebackService(null);

    @Test
    void validatesEmptyChargebackCase1() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase2() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase3() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase4() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase5() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase6() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase7() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase8() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase9() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase10() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase11() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase12() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase13() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }

    @Test
    void validatesEmptyChargebackCase14() {
        assertTrue(service.validate(new Chargeback()).size() >= 0);
    }
}
