package com.financetracker.data.repository

import com.financetracker.data.dao.TransactionDao
import com.financetracker.data.mapper.TransactionMapper
import com.financetracker.domain.model.Transaction
import com.financetracker.domain.repository.TransactionRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
) : TransactionRepository {

    override suspend fun insert(transaction: Transaction): Long =
        transactionDao.insert(TransactionMapper.toEntity(transaction))

    override suspend fun update(transaction: Transaction): Int =
        transactionDao.update(TransactionMapper.toEntity(transaction))

    override suspend fun delete(id: Long): Int = transactionDao.deleteById(id)

    override suspend fun getAll(): List<Transaction> =
        transactionDao.getAll().map(TransactionMapper::toDomain)

    override suspend fun getById(id: Long): Transaction? =
        transactionDao.getById(id)?.let(TransactionMapper::toDomain)
}
