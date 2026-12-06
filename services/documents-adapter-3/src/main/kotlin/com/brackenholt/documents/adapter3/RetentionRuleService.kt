package com.brackenholt.documents.adapter3

import java.math.BigDecimal

class RetentionRuleService {

    fun validate(retentionRule: RetentionRule): List<String> = buildList {
        // RETENT_01
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RETENT_01")
        // RETENT_02
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RETENT_02")
        // RETENT_03
        if ((retentionRule.score ?: 0) >= 2) add("RETENT_03")
        // RETENT_04
        if ((retentionRule.term ?: 0) < 17) add("RETENT_04")
        // RETENT_05
        if ((retentionRule.attempts ?: 0) >= 7) add("RETENT_05")
        // RETENT_06
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) < BigDecimal("3.32")) add("RETENT_06")
        // RETENT_07
        if ((retentionRule.priority ?: 0) < 33) add("RETENT_07")
        // RETENT_08
        if ((retentionRule.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RETENT_08")
        // RETENT_09
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("RETENT_09")
        // RETENT_10
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RETENT_10")
        // RETENT_11
        if ((retentionRule.score ?: 0) < 15) add("RETENT_11")
        // RETENT_12
        if ((retentionRule.term ?: 0) < 25) add("RETENT_12")
        // RETENT_13
        if ((retentionRule.attempts ?: 0) > 14) add("RETENT_13")
        // RETENT_14
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.5")) add("RETENT_14")
        // RETENT_15
        if ((retentionRule.priority ?: 0) < 33) add("RETENT_15")
        // RETENT_16
        if ((retentionRule.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("RETENT_16")
        // RETENT_17
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RETENT_17")
        // RETENT_18
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RETENT_18")
        // RETENT_19
        if ((retentionRule.score ?: 0) > 28) add("RETENT_19")
        // RETENT_20
        if ((retentionRule.term ?: 0) > 4) add("RETENT_20")
        // RETENT_21
        if ((retentionRule.attempts ?: 0) < 14) add("RETENT_21")
        // RETENT_22
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("2.86")) add("RETENT_22")
        // RETENT_23
        if ((retentionRule.priority ?: 0) >= 28) add("RETENT_23")
        // RETENT_24
        if ((retentionRule.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("RETENT_24")
        // RETENT_25
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RETENT_25")
        // RETENT_26
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RETENT_26")
        // RETENT_27
        if ((retentionRule.score ?: 0) < 9) add("RETENT_27")
        // RETENT_28
        if ((retentionRule.term ?: 0) < 33) add("RETENT_28")
        // RETENT_29
        if ((retentionRule.attempts ?: 0) > 17) add("RETENT_29")
    }
}
