package com.financetracker.domain.model

data class Account(
    val id: Long = 0,
    val name: String,
    val type: Type,
    val balance: Double = 0.0,
    val currency: String = "RUB"
) {
    enum class Type(val title: String) {
        SAVINGS("Сбережения"),
        INVESTMENTS_CRYPTO("Криптовалюта"),
        INVESTMENTS_STOCKS("Акции"),
        CASH("Наличные")
    }
}
