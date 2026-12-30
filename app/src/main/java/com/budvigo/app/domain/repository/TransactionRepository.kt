package com.budvigo.app.domain.repository

import com.budvigo.app.domain.model.Transaction

/**
 * Contract for transaction operations
 */
interface TransactionRepository {
    suspend fun insert(transaction: Transaction): Long
    suspend fun update(transaction: Transaction): Int
    suspend fun delete(id: Long): Int
    suspend fun getAll(): List<Transaction>
    suspend fun getById(id: Long): Transaction?
}
