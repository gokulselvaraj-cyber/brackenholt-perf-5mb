package com.brackenholt.documents.adapter3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Document(
    val id: String,
    val createdAt: Instant?,
    val reference: String?,
    val amount: BigDecimal?,
    val expiryDate: LocalDate?,
    val active: Boolean?,
    val externalId: String?,
    val dueDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val term: Int?,
    val customerId: String?,
    val note: String?,
    val priority: Int?,
    val region: String?,
    val attempts: Int?,
    val channel: String?,
    val riskBand: String?,
    val currency: String?,
    val limitAmount: BigDecimal?,
    val accountId: String?,
    val productCode: String?,
)
