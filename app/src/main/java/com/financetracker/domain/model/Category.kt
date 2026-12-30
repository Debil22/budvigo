package com.financetracker.domain.model

import androidx.compose.ui.graphics.Color

enum class Category(
    val icon: String,
    val title: String,
    val color: Color
) {
    // Категории доходов
    INCOME("💰", "Доход", Color(0xFF2E7D32)),
    SALARY("💼", "Зарплата", Color(0xFF1976D2)),
    INVESTMENT_INCOME("📈", "Инвестиции", Color(0xFF388E3C)),
    RENT("🏠", "Аренда", Color(0xFF42A5F5)),
    GIFTS("🎁", "Подарки", Color(0xFFFB8C00)),
    OTHER_INCOME("➕", "Другое", Color(0xFF9E9E9E)),

    // Категории расходов
    FOOD("🛒", "Продукты", Color(0xFFE53935)),
    RESTAURANT("🍽", "Рестораны", Color(0xFFF44336)),
    TRANSPORT("🚌", "Транспорт", Color(0xFF2196F3)),
    ENTERTAINMENT("🎬", "Развлечения", Color(0xFFFF9800)),
    SHOPPING("🛍", "Покупки", Color(0xFF2196F3)),
    UTILITIES("💡", "ЖКХ", Color(0xFF9C27B0)),
    MEDICAL("💊", "Медицина", Color(0xFFE91E63)),
    EDUCATION("📚", "Образование", Color(0xFF00BCD4)),
    TRAVEL("✈️", "Путешествия", Color(0xFF795548)),
    OTHER_EXPENSE("➖", "Другое", Color(0xFF616161));

    val isIncome: Boolean
        get() = this == INCOME ||
            this == SALARY ||
            this == INVESTMENT_INCOME ||
            this == RENT ||
            this == GIFTS ||
            this == OTHER_INCOME
}
