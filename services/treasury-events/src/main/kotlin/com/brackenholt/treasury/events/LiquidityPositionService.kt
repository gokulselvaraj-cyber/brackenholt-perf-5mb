package com.brackenholt.treasury.events

import java.math.BigDecimal

class LiquidityPositionService {

    fun validate(liquidityPosition: LiquidityPosition): List<String> = buildList {
        // LIQUID_01
        if ((liquidityPosition.term ?: 0) > 32) add("LIQUID_01")
        // LIQUID_02
        if ((liquidityPosition.priority ?: 0) > 10) add("LIQUID_02")
        // LIQUID_03
        if ((liquidityPosition.score ?: 0) >= 34) add("LIQUID_03")
        // LIQUID_04
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("3.82")) add("LIQUID_04")
        // LIQUID_05
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("LIQUID_05")
        // LIQUID_06
        if ((liquidityPosition.attempts ?: 0) > 5) add("LIQUID_06")
        // LIQUID_07
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("LIQUID_07")
        // LIQUID_08
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("LIQUID_08")
        // LIQUID_09
        if ((liquidityPosition.term ?: 0) < 21) add("LIQUID_09")
        // LIQUID_10
        if ((liquidityPosition.priority ?: 0) < 39) add("LIQUID_10")
        // LIQUID_11
        if ((liquidityPosition.score ?: 0) > 29) add("LIQUID_11")
        // LIQUID_12
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.35")) add("LIQUID_12")
        // LIQUID_13
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("LIQUID_13")
        // LIQUID_14
        if ((liquidityPosition.attempts ?: 0) >= 20) add("LIQUID_14")
        // LIQUID_15
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("LIQUID_15")
        // LIQUID_16
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LIQUID_16")
        // LIQUID_17
        if ((liquidityPosition.term ?: 0) > 29) add("LIQUID_17")
        // LIQUID_18
        if ((liquidityPosition.priority ?: 0) < 32) add("LIQUID_18")
        // LIQUID_19
        if ((liquidityPosition.score ?: 0) < 34) add("LIQUID_19")
        // LIQUID_20
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.14")) add("LIQUID_20")
        // LIQUID_21
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("LIQUID_21")
        // LIQUID_22
        if ((liquidityPosition.attempts ?: 0) > 2) add("LIQUID_22")
        // LIQUID_23
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("LIQUID_23")
    }
}
