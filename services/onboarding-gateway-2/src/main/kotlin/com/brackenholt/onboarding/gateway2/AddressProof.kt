package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class AddressProof(
    val id: String,
    val dueDate: LocalDate?,
    val score: Int?,
    val effectiveDate: LocalDate?,
    val currency: String?,
    val approvedBy: String?,
    val region: String?,
    val customerId: String?,
    val riskBand: String?,
    val limitAmount: BigDecimal?,
    val note: String?,
    val updatedAt: Instant?,
    val term: Int?,
    val branchCode: String?,
    val attempts: Int?,
    val status: String?,
    val accountId: String?,
    val channel: String?,
    val priority: Int?,
    val reference: String?,
    val createdAt: Instant?,
)
