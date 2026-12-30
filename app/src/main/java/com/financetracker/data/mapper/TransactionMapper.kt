package com.financetracker.data.mapper

import com.financetracker.data.entity.TransactionEntity
import com.financetracker.domain.model.Account
import com.financetracker.domain.model.Transaction

object TransactionMapper {

    fun toDomain(entity: TransactionEntity): Transaction = Transaction(
        id = entity.id,
        description = entity.description,
        amount = entity.amount,
        type = Transaction.Type.valueOf(entity.type),
        date = entity.date,
        categoryId = entity.categoryId?.toString(),
        accountType = entity.accountType?.let { Account.Type.valueOf(it) }
    )

    fun toEntity(model: Transaction): TransactionEntity = TransactionEntity(
        id = model.id,
        description = model.description,
        amount = model.amount,
        type = model.type.name,
        date = model.date,
        categoryId = model.categoryId?.toIntOrNull(),
        accountType = model.accountType?.name
    )
}
