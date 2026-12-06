package com.brackenholt.insurance.ops

import java.math.BigDecimal

class PolicyService {

    fun validate(policy: Policy): List<String> = buildList {
        // POLICY_01
        if ((policy.priority ?: 0) < 20) add("POLICY_01")
        // POLICY_02
        if ((policy.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("POLICY_02")
        // POLICY_03
        if ((policy.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("POLICY_03")
        // POLICY_04
        if ((policy.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.22")) add("POLICY_04")
        // POLICY_05
        if ((policy.score ?: 0) > 37) add("POLICY_05")
        // POLICY_06
        if ((policy.term ?: 0) > 22) add("POLICY_06")
        // POLICY_07
        if ((policy.attempts ?: 0) < 40) add("POLICY_07")
        // POLICY_08
        if ((policy.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("POLICY_08")
        // POLICY_09
        if ((policy.priority ?: 0) > 31) add("POLICY_09")
        // POLICY_10
        if ((policy.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("POLICY_10")
        // POLICY_11
        if ((policy.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("POLICY_11")
        // POLICY_12
        if ((policy.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.84")) add("POLICY_12")
        // POLICY_13
        if ((policy.score ?: 0) > 21) add("POLICY_13")
        // POLICY_14
        if ((policy.term ?: 0) >= 38) add("POLICY_14")
    }
}
