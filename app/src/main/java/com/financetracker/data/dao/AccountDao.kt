package com.financetracker.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.financetracker.data.entity.AccountEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(account: AccountEntity): Long

    @Update
    suspend fun update(account: AccountEntity): Int

    @Delete
    suspend fun delete(account: AccountEntity): Int

    @Query("DELETE FROM accounts WHERE id = :id")
    suspend fun deleteById(id: Long): Int

    @Query("SELECT * FROM accounts ORDER BY name")
    fun getAll(): Flow<List<AccountEntity>>

    @Query("SELECT * FROM accounts ORDER BY name")
    suspend fun getAllBlocking(): List<AccountEntity>

    @Query("SELECT * FROM accounts WHERE id = :id")
    suspend fun getById(id: Long): AccountEntity?

    @Query("SELECT * FROM accounts WHERE type = 'SAVINGS' OR type = 'INVESTMENTS_STOCKS'")
    suspend fun getBankAccounts(): List<AccountEntity>

    @Query("SELECT * FROM accounts WHERE type = 'INVESTMENTS_CRYPTO'")
    suspend fun getCryptoAccounts(): List<AccountEntity>

    @Query("SELECT * FROM accounts WHERE name LIKE '%' || :searchTerm || '%'")
    fun searchAccounts(searchTerm: String): Flow<List<AccountEntity>>

    @Query("SELECT SUM(balance) FROM accounts WHERE type = 'SAVINGS'")
    suspend fun getTotalSavingsBalance(): Double?

    @Query("SELECT SUM(balance) FROM accounts WHERE type = 'INVESTMENTS_CRYPTO'")
    suspend fun getTotalCryptoBalance(): Double?
}
