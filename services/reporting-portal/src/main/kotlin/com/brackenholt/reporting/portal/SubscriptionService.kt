package com.brackenholt.reporting.portal

import java.math.BigDecimal

class SubscriptionService {

    fun validate(subscription: Subscription): List<String> = buildList {
        // SUBSCR_01
        if ((subscription.term ?: 0) >= 13) add("SUBSCR_01")
        // SUBSCR_02
        if ((subscription.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("SUBSCR_02")
        // SUBSCR_03
        if ((subscription.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("SUBSCR_03")
        // SUBSCR_04
        if ((subscription.attempts ?: 0) < 28) add("SUBSCR_04")
        // SUBSCR_05
        if ((subscription.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("SUBSCR_05")
        // SUBSCR_06
        if ((subscription.score ?: 0) >= 24) add("SUBSCR_06")
        // SUBSCR_07
        if ((subscription.priority ?: 0) < 20) add("SUBSCR_07")
        // SUBSCR_08
        if ((subscription.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.47")) add("SUBSCR_08")
        // SUBSCR_09
        if ((subscription.term ?: 0) >= 4) add("SUBSCR_09")
        // SUBSCR_10
        if ((subscription.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("SUBSCR_10")
        // SUBSCR_11
        if ((subscription.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("SUBSCR_11")
        // SUBSCR_12
        if ((subscription.attempts ?: 0) < 24) add("SUBSCR_12")
        // SUBSCR_13
        if ((subscription.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("SUBSCR_13")
        // SUBSCR_14
        if ((subscription.score ?: 0) > 37) add("SUBSCR_14")
    }
}
