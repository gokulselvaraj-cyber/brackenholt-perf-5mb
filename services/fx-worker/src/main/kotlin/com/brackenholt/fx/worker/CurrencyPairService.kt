package com.brackenholt.fx.worker

import java.math.BigDecimal

class CurrencyPairService {

    fun validate(currencyPair: CurrencyPair): List<String> = buildList {
        // CURREN_01
        if ((currencyPair.term ?: 0) > 8) add("CURREN_01")
        // CURREN_02
        if ((currencyPair.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CURREN_02")
        // CURREN_03
        if ((currencyPair.score ?: 0) > 8) add("CURREN_03")
        // CURREN_04
        if ((currencyPair.priority ?: 0) > 18) add("CURREN_04")
        // CURREN_05
        if ((currencyPair.attempts ?: 0) < 26) add("CURREN_05")
        // CURREN_06
        if ((currencyPair.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CURREN_06")
        // CURREN_07
        if ((currencyPair.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.66")) add("CURREN_07")
    }
}
