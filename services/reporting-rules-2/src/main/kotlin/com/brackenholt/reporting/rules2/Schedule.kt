package com.brackenholt.reporting.rules2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Schedule(
    val id: String,
    val branchCode: String?,
    val expiryDate: LocalDate?,
    val note: String?,
    val attempts: Int?,
    val amount: BigDecimal?,
    val accountId: String?,
    val customerId: String?,
    val riskBand: String?,
    val externalId: String?,
    val dueDate: LocalDate?,
    val region: String?,
    val productCode: String?,
    val term: Int?,
    val approvedBy: String?,
    val channel: String?,
    val updatedAt: Instant?,
    val createdAt: Instant?,
    val reference: String?,
    val score: Int?,
    val ratePercent: BigDecimal?,
)
