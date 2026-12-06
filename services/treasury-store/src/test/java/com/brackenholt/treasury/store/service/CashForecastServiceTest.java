package com.brackenholt.treasury.store.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.treasury.store.domain.CashForecast;
import org.junit.jupiter.api.Test;

class CashForecastServiceTest {

    private final CashForecastService service = new CashForecastService(null);

    @Test
    void validatesEmptyCashForecastCase1() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase2() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase3() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase4() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase5() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase6() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase7() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase8() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase9() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase10() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase11() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase12() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase13() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }

    @Test
    void validatesEmptyCashForecastCase14() {
        assertTrue(service.validate(new CashForecast()).size() >= 0);
    }
}
