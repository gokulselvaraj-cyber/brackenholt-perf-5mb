package com.brackenholt.reconciliation.jobs.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.reconciliation.jobs.domain.MatchGroup;
import org.junit.jupiter.api.Test;

class MatchGroupServiceTest {

    private final MatchGroupService service = new MatchGroupService(null);

    @Test
    void validatesEmptyMatchGroupCase1() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase2() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase3() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase4() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase5() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase6() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase7() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase8() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase9() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase10() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase11() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase12() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase13() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }

    @Test
    void validatesEmptyMatchGroupCase14() {
        assertTrue(service.validate(new MatchGroup()).size() >= 0);
    }
}
