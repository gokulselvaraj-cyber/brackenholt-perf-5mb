package com.brackenholt.fx.worker

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Netting(
    val id: String,
    val accountId: String?,
    val approvedBy: String?,
    val externalId: String?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val updatedAt: Instant?,
    val branchCode: String?,
    val productCode: String?,
    val channel: String?,
    val score: Int?,
    val riskBand: String?,
    val reference: String?,
    val expiryDate: LocalDate?,
    val note: String?,
    val createdAt: Instant?,
    val currency: String?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val term: Int?,
)
