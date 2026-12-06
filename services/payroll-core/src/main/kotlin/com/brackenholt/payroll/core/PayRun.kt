package com.brackenholt.payroll.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class PayRun(
    val id: String,
    val dueDate: LocalDate?,
    val createdAt: Instant?,
    val productCode: String?,
    val expiryDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val riskBand: String?,
    val currency: String?,
    val region: String?,
    val updatedAt: Instant?,
    val amount: BigDecimal?,
    val note: String?,
    val active: Boolean?,
    val priority: Int?,
    val reasonCode: String?,
    val effectiveDate: LocalDate?,
    val channel: String?,
    val branchCode: String?,
    val reference: String?,
    val customerId: String?,
    val ratePercent: BigDecimal?,
)
