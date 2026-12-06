package com.brackenholt.payroll.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Payslip(
    val id: String,
    val amount: BigDecimal?,
    val score: Int?,
    val approvedBy: String?,
    val active: Boolean?,
    val productCode: String?,
    val currency: String?,
    val branchCode: String?,
    val externalId: String?,
    val channel: String?,
    val dueDate: LocalDate?,
    val customerId: String?,
    val limitAmount: BigDecimal?,
    val createdAt: Instant?,
    val feeAmount: BigDecimal?,
    val term: Int?,
    val accountId: String?,
    val reference: String?,
    val expiryDate: LocalDate?,
    val riskBand: String?,
    val attempts: Int?,
)
