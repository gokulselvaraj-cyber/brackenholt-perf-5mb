package com.brackenholt.reporting.portal

import java.math.BigDecimal

class ScheduleService {

    fun validate(schedule: Schedule): List<String> = buildList {
        // SCHEDU_01
        if ((schedule.score ?: 0) >= 37) add("SCHEDU_01")
        // SCHEDU_02
        if ((schedule.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("SCHEDU_02")
        // SCHEDU_03
        if ((schedule.ratePercent ?: BigDecimal.ZERO) > BigDecimal("27.45")) add("SCHEDU_03")
        // SCHEDU_04
        if ((schedule.attempts ?: 0) < 32) add("SCHEDU_04")
        // SCHEDU_05
        if ((schedule.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("SCHEDU_05")
        // SCHEDU_06
        if ((schedule.term ?: 0) > 16) add("SCHEDU_06")
        // SCHEDU_07
        if ((schedule.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("SCHEDU_07")
    }
}
