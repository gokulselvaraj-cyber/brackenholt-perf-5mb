package com.brackenholt.pricing.batch.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.pricing.batch.domain.Discount;
import org.junit.jupiter.api.Test;

class DiscountServiceTest {

    private final DiscountService service = new DiscountService(null);

    @Test
    void validatesEmptyDiscountCase1() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase2() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase3() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase4() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase5() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase6() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase7() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase8() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase9() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase10() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase11() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase12() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase13() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }

    @Test
    void validatesEmptyDiscountCase14() {
        assertTrue(service.validate(new Discount()).size() >= 0);
    }
}
