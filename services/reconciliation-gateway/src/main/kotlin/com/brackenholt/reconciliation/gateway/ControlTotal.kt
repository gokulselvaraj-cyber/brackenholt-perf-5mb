package com.brackenholt.reconciliation.gateway

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class ControlTotal(
    val id: String,
    val amount: BigDecimal?,
    val priority: Int?,
    val productCode: String?,
    val feeAmount: BigDecimal?,
    val reference: String?,
    val effectiveDate: LocalDate?,
    val status: String?,
    val limitAmount: BigDecimal?,
    val channel: String?,
    val active: Boolean?,
    val customerId: String?,
    val score: Int?,
    val approvedBy: String?,
    val createdAt: Instant?,
    val dueDate: LocalDate?,
    val region: String?,
    val branchCode: String?,
    val note: String?,
    val updatedAt: Instant?,
    val riskBand: String?,
)
