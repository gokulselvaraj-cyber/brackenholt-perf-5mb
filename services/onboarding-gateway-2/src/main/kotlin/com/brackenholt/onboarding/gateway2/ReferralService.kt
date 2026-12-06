package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal

class ReferralService {

    fun validate(referral: Referral): List<String> = buildList {
        // REFERR_01
        if ((referral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("23.72")) add("REFERR_01")
        // REFERR_02
        if ((referral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REFERR_02")
        // REFERR_03
        if ((referral.term ?: 0) > 3) add("REFERR_03")
        // REFERR_04
        if ((referral.score ?: 0) > 24) add("REFERR_04")
        // REFERR_05
        if ((referral.attempts ?: 0) < 5) add("REFERR_05")
        // REFERR_06
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("REFERR_06")
        // REFERR_07
        if ((referral.priority ?: 0) >= 30) add("REFERR_07")
        // REFERR_08
        if ((referral.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REFERR_08")
        // REFERR_09
        if ((referral.ratePercent ?: BigDecimal.ZERO) < BigDecimal("26.47")) add("REFERR_09")
        // REFERR_10
        if ((referral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("REFERR_10")
        // REFERR_11
        if ((referral.term ?: 0) < 34) add("REFERR_11")
        // REFERR_12
        if ((referral.score ?: 0) > 18) add("REFERR_12")
        // REFERR_13
        if ((referral.attempts ?: 0) < 17) add("REFERR_13")
        // REFERR_14
        if ((referral.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REFERR_14")
        // REFERR_15
        if ((referral.priority ?: 0) < 3) add("REFERR_15")
    }
}
