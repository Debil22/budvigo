package com.financetracker.domain.model

import java.time.LocalDate

data class Transaction(
    val id: Long = 0,
    val description: String,
    val amount: Double,
    val type: Type,
    val date: LocalDate = LocalDate.now(),
    val categoryId: String? = null,
    val accountType: Account.Type? = null
) {
    enum class Type {
        INCOME,
        EXPENSE
    }
}
