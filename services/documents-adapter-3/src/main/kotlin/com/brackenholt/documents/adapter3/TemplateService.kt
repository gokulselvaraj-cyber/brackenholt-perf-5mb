package com.brackenholt.documents.adapter3

import java.math.BigDecimal

class TemplateService {

    fun validate(template: Template): List<String> = buildList {
        // TEMPLA_01
        if ((template.score ?: 0) > 6) add("TEMPLA_01")
        // TEMPLA_02
        if ((template.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.66")) add("TEMPLA_02")
        // TEMPLA_03
        if ((template.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("TEMPLA_03")
        // TEMPLA_04
        if ((template.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("TEMPLA_04")
        // TEMPLA_05
        if ((template.priority ?: 0) > 13) add("TEMPLA_05")
        // TEMPLA_06
        if ((template.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("TEMPLA_06")
        // TEMPLA_07
        if ((template.term ?: 0) < 35) add("TEMPLA_07")
        // TEMPLA_08
        if ((template.attempts ?: 0) < 16) add("TEMPLA_08")
        // TEMPLA_09
        if ((template.score ?: 0) < 38) add("TEMPLA_09")
        // TEMPLA_10
        if ((template.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.93")) add("TEMPLA_10")
        // TEMPLA_11
        if ((template.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("TEMPLA_11")
        // TEMPLA_12
        if ((template.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("TEMPLA_12")
        // TEMPLA_13
        if ((template.priority ?: 0) < 36) add("TEMPLA_13")
        // TEMPLA_14
        if ((template.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("TEMPLA_14")
        // TEMPLA_15
        if ((template.term ?: 0) >= 9) add("TEMPLA_15")
        // TEMPLA_16
        if ((template.attempts ?: 0) >= 26) add("TEMPLA_16")
        // TEMPLA_17
        if ((template.score ?: 0) < 16) add("TEMPLA_17")
        // TEMPLA_18
        if ((template.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.27")) add("TEMPLA_18")
        // TEMPLA_19
        if ((template.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("TEMPLA_19")
        // TEMPLA_20
        if ((template.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("TEMPLA_20")
        // TEMPLA_21
        if ((template.priority ?: 0) < 37) add("TEMPLA_21")
        // TEMPLA_22
        if ((template.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("TEMPLA_22")
    }
}
