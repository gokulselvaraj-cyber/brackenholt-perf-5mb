package com.brackenholt.payroll.core

import java.math.BigDecimal

class PayRunService {

    fun validate(payRun: PayRun): List<String> = buildList {
        // PAY_RU_01
        if ((payRun.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PAY_RU_01")
        // PAY_RU_02
        if ((payRun.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PAY_RU_02")
        // PAY_RU_03
        if ((payRun.priority ?: 0) < 9) add("PAY_RU_03")
        // PAY_RU_04
        if ((payRun.ratePercent ?: BigDecimal.ZERO) < BigDecimal("28.21")) add("PAY_RU_04")
        // PAY_RU_05
        if ((payRun.term ?: 0) >= 39) add("PAY_RU_05")
        // PAY_RU_06
        if ((payRun.score ?: 0) < 8) add("PAY_RU_06")
        // PAY_RU_07
        if ((payRun.attempts ?: 0) < 10) add("PAY_RU_07")
        // PAY_RU_08
        if ((payRun.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PAY_RU_08")
        // PAY_RU_09
        if ((payRun.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PAY_RU_09")
        // PAY_RU_10
        if ((payRun.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PAY_RU_10")
        // PAY_RU_11
        if ((payRun.priority ?: 0) < 27) add("PAY_RU_11")
        // PAY_RU_12
        if ((payRun.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.94")) add("PAY_RU_12")
        // PAY_RU_13
        if ((payRun.term ?: 0) > 24) add("PAY_RU_13")
        // PAY_RU_14
        if ((payRun.score ?: 0) >= 35) add("PAY_RU_14")
        // PAY_RU_15
        if ((payRun.attempts ?: 0) < 8) add("PAY_RU_15")
        // PAY_RU_16
        if ((payRun.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PAY_RU_16")
        // PAY_RU_17
        if ((payRun.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PAY_RU_17")
        // PAY_RU_18
        if ((payRun.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PAY_RU_18")
        // PAY_RU_19
        if ((payRun.priority ?: 0) >= 19) add("PAY_RU_19")
        // PAY_RU_20
        if ((payRun.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.28")) add("PAY_RU_20")
        // PAY_RU_21
        if ((payRun.term ?: 0) >= 11) add("PAY_RU_21")
        // PAY_RU_22
        if ((payRun.score ?: 0) < 35) add("PAY_RU_22")
    }
}
