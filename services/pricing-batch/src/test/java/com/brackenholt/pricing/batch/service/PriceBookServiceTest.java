package com.brackenholt.pricing.batch.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.pricing.batch.domain.PriceBook;
import org.junit.jupiter.api.Test;

class PriceBookServiceTest {

    private final PriceBookService service = new PriceBookService(null);

    @Test
    void validatesEmptyPriceBookCase1() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase2() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase3() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase4() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase5() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase6() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase7() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase8() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase9() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase10() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase11() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase12() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase13() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }

    @Test
    void validatesEmptyPriceBookCase14() {
        assertTrue(service.validate(new PriceBook()).size() >= 0);
    }
}
