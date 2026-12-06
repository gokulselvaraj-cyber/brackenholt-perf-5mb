package com.brackenholt.treasury.events

import java.math.BigDecimal

class CashForecastService {

    fun validate(cashForecast: CashForecast): List<String> = buildList {
        // CASH_F_01
        if ((cashForecast.term ?: 0) >= 27) add("CASH_F_01")
        // CASH_F_02
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CASH_F_02")
        // CASH_F_03
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.02")) add("CASH_F_03")
        // CASH_F_04
        if ((cashForecast.attempts ?: 0) > 21) add("CASH_F_04")
        // CASH_F_05
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CASH_F_05")
        // CASH_F_06
        if ((cashForecast.score ?: 0) >= 18) add("CASH_F_06")
        // CASH_F_07
        if ((cashForecast.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("CASH_F_07")
        // CASH_F_08
        if ((cashForecast.priority ?: 0) >= 5) add("CASH_F_08")
        // CASH_F_09
        if ((cashForecast.term ?: 0) > 13) add("CASH_F_09")
        // CASH_F_10
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_10")
        // CASH_F_11
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) > BigDecimal("23.74")) add("CASH_F_11")
        // CASH_F_12
        if ((cashForecast.attempts ?: 0) > 33) add("CASH_F_12")
        // CASH_F_13
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_13")
        // CASH_F_14
        if ((cashForecast.score ?: 0) > 27) add("CASH_F_14")
        // CASH_F_15
        if ((cashForecast.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CASH_F_15")
        // CASH_F_16
        if ((cashForecast.priority ?: 0) >= 26) add("CASH_F_16")
        // CASH_F_17
        if ((cashForecast.term ?: 0) >= 23) add("CASH_F_17")
        // CASH_F_18
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CASH_F_18")
        // CASH_F_19
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.16")) add("CASH_F_19")
        // CASH_F_20
        if ((cashForecast.attempts ?: 0) >= 16) add("CASH_F_20")
        // CASH_F_21
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_21")
        // CASH_F_22
        if ((cashForecast.score ?: 0) >= 17) add("CASH_F_22")
        // CASH_F_23
        if ((cashForecast.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CASH_F_23")
        // CASH_F_24
        if ((cashForecast.priority ?: 0) < 37) add("CASH_F_24")
        // CASH_F_25
        if ((cashForecast.term ?: 0) > 17) add("CASH_F_25")
        // CASH_F_26
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CASH_F_26")
        // CASH_F_27
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("15.16")) add("CASH_F_27")
        // CASH_F_28
        if ((cashForecast.attempts ?: 0) >= 8) add("CASH_F_28")
        // CASH_F_29
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_29")
    }
}
