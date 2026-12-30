package com.financetracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.financetracker.domain.model.Account
import java.time.LocalDate

@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val balance: Double = 0.0,
    val type: String,
    val currency: String = "RUB",
    val createdAt: LocalDate = LocalDate.now()
) {
    companion object {
        fun fromDomain(model: Account): AccountEntity = AccountEntity(
            id = model.id,
            name = model.name,
            balance = model.balance,
            type = model.type.name,
            currency = model.currency
        )

        fun toDomain(entity: AccountEntity): Account = Account(
            id = entity.id,
            name = entity.name,
            balance = entity.balance,
            type = Account.Type.valueOf(entity.type),
            currency = entity.currency
        )
    }
}
