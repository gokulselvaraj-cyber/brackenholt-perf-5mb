package com.brackenholt.payroll.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Employer(
    val id: String,
    val approvedBy: String?,
    val region: String?,
    val ratePercent: BigDecimal?,
    val productCode: String?,
    val riskBand: String?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val active: Boolean?,
    val priority: Int?,
    val createdAt: Instant?,
    val reasonCode: String?,
    val status: String?,
    val score: Int?,
    val effectiveDate: LocalDate?,
    val expiryDate: LocalDate?,
    val branchCode: String?,
    val updatedAt: Instant?,
    val channel: String?,
    val reference: String?,
    val externalId: String?,
)
