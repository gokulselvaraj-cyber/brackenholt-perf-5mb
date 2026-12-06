package com.brackenholt.treasury.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Counterparty(
    val id: String,
    val region: String?,
    val status: String?,
    val amount: BigDecimal?,
    val currency: String?,
    val externalId: String?,
    val dueDate: LocalDate?,
    val term: Int?,
    val limitAmount: BigDecimal?,
    val channel: String?,
    val updatedAt: Instant?,
    val active: Boolean?,
    val customerId: String?,
    val createdAt: Instant?,
    val note: String?,
    val approvedBy: String?,
    val branchCode: String?,
    val reference: String?,
    val score: Int?,
    val productCode: String?,
    val riskBand: String?,
)
