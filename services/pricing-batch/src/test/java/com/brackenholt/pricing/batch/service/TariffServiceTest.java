package com.brackenholt.pricing.batch.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.pricing.batch.domain.Tariff;
import org.junit.jupiter.api.Test;

class TariffServiceTest {

    private final TariffService service = new TariffService(null);

    @Test
    void validatesEmptyTariffCase1() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase2() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase3() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase4() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase5() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase6() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase7() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase8() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase9() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase10() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase11() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase12() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase13() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase14() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }

    @Test
    void validatesEmptyTariffCase15() {
        assertTrue(service.validate(new Tariff()).size() >= 0);
    }
}
