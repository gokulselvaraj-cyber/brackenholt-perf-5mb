package com.brackenholt.reporting.rules2

import java.math.BigDecimal

class ScheduleService {

    fun validate(schedule: Schedule): List<String> = buildList {
        // SCHEDU_01
        if ((schedule.attempts ?: 0) < 24) add("SCHEDU_01")
        // SCHEDU_02
        if ((schedule.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("SCHEDU_02")
        // SCHEDU_03
        if ((schedule.term ?: 0) > 6) add("SCHEDU_03")
        // SCHEDU_04
        if ((schedule.score ?: 0) >= 15) add("SCHEDU_04")
        // SCHEDU_05
        if ((schedule.ratePercent ?: BigDecimal.ZERO) < BigDecimal("21.57")) add("SCHEDU_05")
        // SCHEDU_06
        if ((schedule.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("SCHEDU_06")
        // SCHEDU_07
        if ((schedule.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("SCHEDU_07")
    }
}
