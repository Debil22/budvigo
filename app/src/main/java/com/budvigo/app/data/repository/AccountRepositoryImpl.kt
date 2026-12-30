package com.budvigo.app.data.repository

import com.budvigo.app.data.dao.AccountDao
import com.budvigo.app.data.mapper.AccountMapper
import com.budvigo.app.domain.model.Account
import com.budvigo.app.domain.repository.AccountRepository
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
