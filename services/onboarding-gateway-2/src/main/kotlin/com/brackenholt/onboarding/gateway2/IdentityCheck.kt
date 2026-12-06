package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class IdentityCheck(
    val id: String,
    val ratePercent: BigDecimal?,
    val reference: String?,
    val approvedBy: String?,
    val note: String?,
    val createdAt: Instant?,
    val status: String?,
    val term: Int?,
    val expiryDate: LocalDate?,
    val branchCode: String?,
    val amount: BigDecimal?,
    val effectiveDate: LocalDate?,
    val reasonCode: String?,
    val riskBand: String?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val channel: String?,
    val limitAmount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val productCode: String?,
    val externalId: String?,
)
