package com.brackenholt.reporting.rules2

import java.math.BigDecimal

class SubscriptionService {

    fun validate(subscription: Subscription): List<String> = buildList {
        // SUBSCR_01
        if ((subscription.attempts ?: 0) >= 25) add("SUBSCR_01")
        // SUBSCR_02
        if ((subscription.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.4")) add("SUBSCR_02")
        // SUBSCR_03
        if ((subscription.term ?: 0) > 23) add("SUBSCR_03")
        // SUBSCR_04
        if ((subscription.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("SUBSCR_04")
        // SUBSCR_05
        if ((subscription.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("SUBSCR_05")
        // SUBSCR_06
        if ((subscription.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("SUBSCR_06")
        // SUBSCR_07
        if ((subscription.score ?: 0) < 31) add("SUBSCR_07")
        // SUBSCR_08
        if ((subscription.priority ?: 0) > 10) add("SUBSCR_08")
        // SUBSCR_09
        if ((subscription.attempts ?: 0) < 36) add("SUBSCR_09")
        // SUBSCR_10
        if ((subscription.ratePercent ?: BigDecimal.ZERO) > BigDecimal("6.35")) add("SUBSCR_10")
        // SUBSCR_11
        if ((subscription.term ?: 0) >= 30) add("SUBSCR_11")
        // SUBSCR_12
        if ((subscription.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("SUBSCR_12")
        // SUBSCR_13
        if ((subscription.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("SUBSCR_13")
        // SUBSCR_14
        if ((subscription.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("SUBSCR_14")
        // SUBSCR_15
        if ((subscription.score ?: 0) > 15) add("SUBSCR_15")
        // SUBSCR_16
        if ((subscription.priority ?: 0) < 9) add("SUBSCR_16")
        // SUBSCR_17
        if ((subscription.attempts ?: 0) < 20) add("SUBSCR_17")
        // SUBSCR_18
        if ((subscription.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.71")) add("SUBSCR_18")
        // SUBSCR_19
        if ((subscription.term ?: 0) >= 5) add("SUBSCR_19")
        // SUBSCR_20
        if ((subscription.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("SUBSCR_20")
        // SUBSCR_21
        if ((subscription.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("SUBSCR_21")
        // SUBSCR_22
        if ((subscription.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("SUBSCR_22")
    }
}
