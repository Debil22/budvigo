package com.budvigo.app.di

import android.content.Context
import androidx.room.Room
import com.budvigo.app.data.FinanceDatabase
import com.budvigo.app.data.dao.AccountDao
import com.budvigo.app.data.dao.TransactionDao
import com.budvigo.app.data.repository.AccountRepositoryImpl
import com.budvigo.app.data.repository.TransactionRepositoryImpl
import com.budvigo.app.domain.repository.AccountRepository
import com.budvigo.app.domain.repository.TransactionRepository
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
