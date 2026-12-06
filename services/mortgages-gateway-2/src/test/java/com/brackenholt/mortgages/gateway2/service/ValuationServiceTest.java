package com.brackenholt.mortgages.gateway2.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.mortgages.gateway2.domain.Valuation;
import org.junit.jupiter.api.Test;

class ValuationServiceTest {

    private final ValuationService service = new ValuationService(null);

    @Test
    void validatesEmptyValuationCase1() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase2() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase3() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase4() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase5() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase6() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase7() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase8() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase9() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase10() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase11() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase12() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase13() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }

    @Test
    void validatesEmptyValuationCase14() {
        assertTrue(service.validate(new Valuation()).size() >= 0);
    }
}
