package com.financetracker.di

import android.content.Context
import androidx.room.Room
import com.financetracker.data.FinanceDatabase
import com.financetracker.data.dao.AccountDao
import com.financetracker.data.dao.TransactionDao
import com.financetracker.data.repository.AccountRepositoryImpl
import com.financetracker.data.repository.TransactionRepositoryImpl
import com.financetracker.domain.repository.AccountRepository
import com.financetracker.domain.repository.TransactionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FinanceDatabase =
        Room.databaseBuilder(
            context.applicationContext,
            FinanceDatabase::class.java,
            "finance_database"
        ).build()

    @Provides
    @Singleton
    fun provideTransactionDao(database: FinanceDatabase): TransactionDao = database.transactionDao()

    @Provides
    @Singleton
    fun provideAccountDao(database: FinanceDatabase): AccountDao = database.accountDao()

    @Provides
    @Singleton
    fun provideTransactionRepository(dao: TransactionDao): TransactionRepository =
        TransactionRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideAccountRepository(dao: AccountDao): AccountRepository =
        AccountRepositoryImpl(dao)
}
