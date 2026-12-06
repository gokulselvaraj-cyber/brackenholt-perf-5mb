package com.brackenholt.documents.adapter3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Signature(
    val id: String,
    val updatedAt: Instant?,
    val amount: BigDecimal?,
    val productCode: String?,
    val currency: String?,
    val createdAt: Instant?,
    val externalId: String?,
    val score: Int?,
    val active: Boolean?,
    val customerId: String?,
    val status: String?,
    val note: String?,
    val accountId: String?,
    val region: String?,
    val reference: String?,
    val priority: Int?,
    val dueDate: LocalDate?,
    val expiryDate: LocalDate?,
    val channel: String?,
    val approvedBy: String?,
    val term: Int?,
)
