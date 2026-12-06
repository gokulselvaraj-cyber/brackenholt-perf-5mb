package com.brackenholt.treasury.adapter2

import java.math.BigDecimal

class LiquidityPositionService {

    fun validate(liquidityPosition: LiquidityPosition): List<String> = buildList {
        // LIQUID_01
        if ((liquidityPosition.priority ?: 0) < 6) add("LIQUID_01")
        // LIQUID_02
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("7.41")) add("LIQUID_02")
        // LIQUID_03
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("LIQUID_03")
        // LIQUID_04
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("LIQUID_04")
        // LIQUID_05
        if ((liquidityPosition.term ?: 0) >= 17) add("LIQUID_05")
        // LIQUID_06
        if ((liquidityPosition.score ?: 0) < 7) add("LIQUID_06")
        // LIQUID_07
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("LIQUID_07")
        // LIQUID_08
        if ((liquidityPosition.attempts ?: 0) > 9) add("LIQUID_08")
        // LIQUID_09
        if ((liquidityPosition.priority ?: 0) >= 6) add("LIQUID_09")
        // LIQUID_10
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.64")) add("LIQUID_10")
        // LIQUID_11
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("LIQUID_11")
        // LIQUID_12
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("LIQUID_12")
        // LIQUID_13
        if ((liquidityPosition.term ?: 0) < 36) add("LIQUID_13")
        // LIQUID_14
        if ((liquidityPosition.score ?: 0) >= 2) add("LIQUID_14")
    }
}
