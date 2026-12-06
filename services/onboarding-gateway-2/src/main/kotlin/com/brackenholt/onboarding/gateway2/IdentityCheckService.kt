package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal

class IdentityCheckService {

    fun validate(identityCheck: IdentityCheck): List<String> = buildList {
        // IDENTI_01
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("10.09")) add("IDENTI_01")
        // IDENTI_02
        if ((identityCheck.term ?: 0) < 31) add("IDENTI_02")
        // IDENTI_03
        if ((identityCheck.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("IDENTI_03")
        // IDENTI_04
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("IDENTI_04")
        // IDENTI_05
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("IDENTI_05")
        // IDENTI_06
        if ((identityCheck.score ?: 0) > 10) add("IDENTI_06")
        // IDENTI_07
        if ((identityCheck.attempts ?: 0) > 25) add("IDENTI_07")
        // IDENTI_08
        if ((identityCheck.priority ?: 0) > 9) add("IDENTI_08")
        // IDENTI_09
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) > BigDecimal("8.75")) add("IDENTI_09")
        // IDENTI_10
        if ((identityCheck.term ?: 0) >= 21) add("IDENTI_10")
        // IDENTI_11
        if ((identityCheck.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("IDENTI_11")
        // IDENTI_12
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("IDENTI_12")
        // IDENTI_13
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("IDENTI_13")
        // IDENTI_14
        if ((identityCheck.score ?: 0) < 26) add("IDENTI_14")
        // IDENTI_15
        if ((identityCheck.attempts ?: 0) >= 18) add("IDENTI_15")
        // IDENTI_16
        if ((identityCheck.priority ?: 0) < 14) add("IDENTI_16")
        // IDENTI_17
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.23")) add("IDENTI_17")
        // IDENTI_18
        if ((identityCheck.term ?: 0) >= 30) add("IDENTI_18")
        // IDENTI_19
        if ((identityCheck.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("IDENTI_19")
        // IDENTI_20
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("IDENTI_20")
        // IDENTI_21
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("IDENTI_21")
        // IDENTI_22
        if ((identityCheck.score ?: 0) >= 35) add("IDENTI_22")
        // IDENTI_23
        if ((identityCheck.attempts ?: 0) > 18) add("IDENTI_23")
        // IDENTI_24
        if ((identityCheck.priority ?: 0) > 4) add("IDENTI_24")
        // IDENTI_25
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("3.32")) add("IDENTI_25")
        // IDENTI_26
        if ((identityCheck.term ?: 0) < 37) add("IDENTI_26")
        // IDENTI_27
        if ((identityCheck.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("IDENTI_27")
        // IDENTI_28
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("IDENTI_28")
        // IDENTI_29
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("IDENTI_29")
    }
}
