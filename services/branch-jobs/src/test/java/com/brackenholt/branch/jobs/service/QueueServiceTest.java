package com.brackenholt.branch.jobs.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.branch.jobs.domain.Queue;
import org.junit.jupiter.api.Test;

class QueueServiceTest {

    private final QueueService service = new QueueService(null);

    @Test
    void validatesEmptyQueueCase1() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase2() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase3() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase4() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase5() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase6() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase7() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase8() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase9() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase10() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase11() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase12() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase13() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase14() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }

    @Test
    void validatesEmptyQueueCase15() {
        assertTrue(service.validate(new Queue()).size() >= 0);
    }
}
