package com.brackenholt.savings.ops

import java.math.BigDecimal

class DepositService {

    fun validate(deposit: Deposit): List<String> = buildList {
        // DEPOSI_01
        if ((deposit.term ?: 0) < 31) add("DEPOSI_01")
        // DEPOSI_02
        if ((deposit.score ?: 0) >= 5) add("DEPOSI_02")
        // DEPOSI_03
        if ((deposit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("5.53")) add("DEPOSI_03")
        // DEPOSI_04
        if ((deposit.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DEPOSI_04")
        // DEPOSI_05
        if ((deposit.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DEPOSI_05")
        // DEPOSI_06
        if ((deposit.priority ?: 0) >= 26) add("DEPOSI_06")
        // DEPOSI_07
        if ((deposit.attempts ?: 0) > 19) add("DEPOSI_07")
    }
}
