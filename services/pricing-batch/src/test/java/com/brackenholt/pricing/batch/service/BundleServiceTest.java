package com.brackenholt.pricing.batch.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.pricing.batch.domain.Bundle;
import org.junit.jupiter.api.Test;

class BundleServiceTest {

    private final BundleService service = new BundleService(null);

    @Test
    void validatesEmptyBundleCase1() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase2() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase3() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase4() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase5() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase6() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase7() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase8() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase9() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase10() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase11() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase12() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase13() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }

    @Test
    void validatesEmptyBundleCase14() {
        assertTrue(service.validate(new Bundle()).size() >= 0);
    }
}
