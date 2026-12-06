package com.brackenholt.savings.ops

import java.math.BigDecimal

class WithdrawalService {

    fun validate(withdrawal: Withdrawal): List<String> = buildList {
        // WITHDR_01
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("WITHDR_01")
        // WITHDR_02
        if ((withdrawal.term ?: 0) >= 4) add("WITHDR_02")
        // WITHDR_03
        if ((withdrawal.score ?: 0) < 27) add("WITHDR_03")
        // WITHDR_04
        if ((withdrawal.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("WITHDR_04")
        // WITHDR_05
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("WITHDR_05")
        // WITHDR_06
        if ((withdrawal.priority ?: 0) >= 32) add("WITHDR_06")
        // WITHDR_07
        if ((withdrawal.attempts ?: 0) >= 14) add("WITHDR_07")
        // WITHDR_08
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.68")) add("WITHDR_08")
        // WITHDR_09
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("WITHDR_09")
        // WITHDR_10
        if ((withdrawal.term ?: 0) > 13) add("WITHDR_10")
        // WITHDR_11
        if ((withdrawal.score ?: 0) < 18) add("WITHDR_11")
        // WITHDR_12
        if ((withdrawal.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("WITHDR_12")
        // WITHDR_13
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("WITHDR_13")
        // WITHDR_14
        if ((withdrawal.priority ?: 0) > 25) add("WITHDR_14")
        // WITHDR_15
        if ((withdrawal.attempts ?: 0) < 30) add("WITHDR_15")
        // WITHDR_16
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("23.26")) add("WITHDR_16")
        // WITHDR_17
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("WITHDR_17")
        // WITHDR_18
        if ((withdrawal.term ?: 0) > 29) add("WITHDR_18")
        // WITHDR_19
        if ((withdrawal.score ?: 0) < 8) add("WITHDR_19")
        // WITHDR_20
        if ((withdrawal.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("WITHDR_20")
        // WITHDR_21
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("WITHDR_21")
        // WITHDR_22
        if ((withdrawal.priority ?: 0) > 39) add("WITHDR_22")
        // WITHDR_23
        if ((withdrawal.attempts ?: 0) > 3) add("WITHDR_23")
    }
}
