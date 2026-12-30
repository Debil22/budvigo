package com.financetracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.financetracker.domain.model.Account
import com.financetracker.domain.model.Transaction
import java.time.LocalDate

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val description: String,
    val amount: Double,
    val type: String, // INCOME или EXPENSE
    val date: LocalDate,
    val categoryId: Int? = null,
    val accountType: String? = null
) {
    companion object {
        fun fromDomain(model: Transaction): TransactionEntity = TransactionEntity(
            id = model.id,
            description = model.description,
            amount = model.amount,
            type = model.type.name,
            date = model.date,
            categoryId = model.categoryId?.toIntOrNull(),
            accountType = model.accountType?.name
        )

        fun toDomain(entity: TransactionEntity): Transaction = Transaction(
            id = entity.id,
            description = entity.description,
            amount = entity.amount,
            type = Transaction.Type.valueOf(entity.type),
            date = entity.date,
            categoryId = entity.categoryId?.toString(),
            accountType = entity.accountType?.let { Account.Type.valueOf(it) }
        )
    }
}
