package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Invitation(
    val id: String,
    val feeAmount: BigDecimal?,
    val expiryDate: LocalDate?,
    val priority: Int?,
    val amount: BigDecimal?,
    val productCode: String?,
    val term: Int?,
    val updatedAt: Instant?,
    val limitAmount: BigDecimal?,
    val currency: String?,
    val riskBand: String?,
    val approvedBy: String?,
    val effectiveDate: LocalDate?,
    val customerId: String?,
    val channel: String?,
    val createdAt: Instant?,
    val active: Boolean?,
    val externalId: String?,
    val status: String?,
    val region: String?,
    val score: Int?,
)
