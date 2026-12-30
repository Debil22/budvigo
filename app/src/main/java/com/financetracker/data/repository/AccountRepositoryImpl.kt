package com.financetracker.data.repository

import com.financetracker.data.dao.AccountDao
import com.financetracker.data.mapper.AccountMapper
import com.financetracker.domain.model.Account
import com.financetracker.domain.repository.AccountRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AccountRepositoryImpl @Inject constructor(
    private val accountDao: AccountDao
) : AccountRepository {

    override suspend fun insert(account: Account): Long =
        accountDao.insert(AccountMapper.toEntity(account))

    override suspend fun update(account: Account): Int =
        accountDao.update(AccountMapper.toEntity(account))

    override suspend fun delete(id: Long): Int = accountDao.deleteById(id)

    override suspend fun getAll(): List<Account> =
        accountDao.getAllBlocking().map(AccountMapper::toDomain)

    override suspend fun getById(id: Long): Account? =
        accountDao.getById(id)?.let(AccountMapper::toDomain)
}
