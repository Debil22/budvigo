package com.financetracker.data.mapper

import com.financetracker.data.entity.AccountEntity
import com.financetracker.domain.model.Account

object AccountMapper {
    fun toDomain(entity: AccountEntity): Account = Account(
        id = entity.id,
        name = entity.name,
        balance = entity.balance,
        type = Account.Type.valueOf(entity.type),
        currency = entity.currency
    )

    fun toEntity(account: Account): AccountEntity = AccountEntity(
        id = account.id,
        name = account.name,
        balance = account.balance,
        type = account.type.name,
        currency = account.currency
    )
}
