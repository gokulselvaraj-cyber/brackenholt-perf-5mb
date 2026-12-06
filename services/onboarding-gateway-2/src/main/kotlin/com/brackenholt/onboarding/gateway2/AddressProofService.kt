package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal

class AddressProofService {

    fun validate(addressProof: AddressProof): List<String> = buildList {
        // ADDRES_01
        if ((addressProof.score ?: 0) > 9) add("ADDRES_01")
        // ADDRES_02
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("ADDRES_02")
        // ADDRES_03
        if ((addressProof.term ?: 0) > 30) add("ADDRES_03")
        // ADDRES_04
        if ((addressProof.attempts ?: 0) >= 24) add("ADDRES_04")
        // ADDRES_05
        if ((addressProof.priority ?: 0) >= 37) add("ADDRES_05")
        // ADDRES_06
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("ADDRES_06")
        // ADDRES_07
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("27.57")) add("ADDRES_07")
        // ADDRES_08
        if ((addressProof.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("ADDRES_08")
    }
}
