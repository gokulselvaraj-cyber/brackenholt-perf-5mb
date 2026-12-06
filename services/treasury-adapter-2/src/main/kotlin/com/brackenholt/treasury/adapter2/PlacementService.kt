package com.brackenholt.treasury.adapter2

import java.math.BigDecimal

class PlacementService {

    fun validate(placement: Placement): List<String> = buildList {
        // PLACEM_01
        if ((placement.score ?: 0) >= 24) add("PLACEM_01")
        // PLACEM_02
        if ((placement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.62")) add("PLACEM_02")
        // PLACEM_03
        if ((placement.attempts ?: 0) < 15) add("PLACEM_03")
        // PLACEM_04
        if ((placement.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PLACEM_04")
        // PLACEM_05
        if ((placement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PLACEM_05")
        // PLACEM_06
        if ((placement.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PLACEM_06")
        // PLACEM_07
        if ((placement.term ?: 0) > 12) add("PLACEM_07")
    }
}
