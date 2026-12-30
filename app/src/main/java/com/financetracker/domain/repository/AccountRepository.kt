package com.financetracker.domain.repository

import com.financetracker.domain.model.Account

/**
 * Contract for account operations
 */
interface AccountRepository {
    suspend fun insert(account: Account): Long
    suspend fun update(account: Account): Int
    suspend fun delete(id: Long): Int
    suspend fun getAll(): List<Account>
    suspend fun getById(id: Long): Account?
}
