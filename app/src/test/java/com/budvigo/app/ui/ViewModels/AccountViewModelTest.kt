package com.budvigo.app.ui.ViewModels

import com.budvigo.app.MainDispatcherRule
import com.budvigo.app.domain.model.Account
import com.budvigo.app.domain.repository.AccountRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AccountViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `initial refresh loads accounts and calculates total balance`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeAccountRepository(
                listOf(
                    account(1, "Cash", 500.5, Account.Type.CASH),
                    account(2, "Savings", 1000.0, Account.Type.SAVINGS)
                )
            )

            val viewModel = AccountViewModel(repository)
            advanceUntilIdle()

            assertEquals(listOf("Cash", "Savings"), viewModel.accounts.value.map { it.name })
            assertEquals(1500.5, viewModel.totalBalance.value, 0.001)
        }

    @Test
    fun `addAccount persists an account and updates total balance`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeAccountRepository()
            val viewModel = AccountViewModel(repository)
            advanceUntilIdle()

            viewModel.addAccount(account(0, "Card", 1500.0, Account.Type.CASH))
            advanceUntilIdle()

            assertEquals(1, repository.items.size)
            assertEquals("Card", viewModel.accounts.value.single().name)
            assertEquals(1500.0, viewModel.totalBalance.value, 0.001)
        }

    @Test
    fun `updateAccount changes balance and total`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeAccountRepository(
                listOf(account(1, "Cash", 500.0, Account.Type.CASH))
            )
            val viewModel = AccountViewModel(repository)
            advanceUntilIdle()

            viewModel.updateAccount(account(1, "Cash", 2000.0, Account.Type.CASH))
            advanceUntilIdle()

            assertEquals(2000.0, repository.items.single().balance, 0.001)
            assertEquals(2000.0, viewModel.totalBalance.value, 0.001)
        }

    @Test
    fun `deleteAccount removes an account and recalculates total`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeAccountRepository(
                listOf(
                    account(1, "Cash", 500.0, Account.Type.CASH),
                    account(2, "Stocks", 1500.0, Account.Type.INVESTMENTS_STOCKS)
                )
            )
            val viewModel = AccountViewModel(repository)
            advanceUntilIdle()

            viewModel.deleteAccount(1)
            advanceUntilIdle()

            assertEquals(listOf(2L), repository.items.map { it.id })
            assertEquals(1, viewModel.accounts.value.size)
            assertEquals("Stocks", viewModel.accounts.value.single().name)
            assertEquals(1500.0, viewModel.totalBalance.value, 0.001)
        }

    @Test
    fun `initial state is empty before refresh completes`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeAccountRepository(
                listOf(account(1, "Cash", 500.0, Account.Type.CASH))
            )
            val viewModel = AccountViewModel(repository)

            assertTrue(viewModel.accounts.value.isEmpty())
            assertEquals(0.0, viewModel.totalBalance.value, 0.001)

            advanceUntilIdle()
            assertEquals(1, viewModel.accounts.value.size)
        }

    private fun account(
        id: Long,
        name: String,
        balance: Double,
        type: Account.Type
    ) = Account(
        id = id,
        name = name,
        type = type,
        balance = balance,
        currency = "RUB"
    )
}

private class FakeAccountRepository(
    initial: List<Account> = emptyList()
) : AccountRepository {

    val items: MutableList<Account> = initial.toMutableList()
    private var nextId: Long = (items.maxOfOrNull { it.id } ?: 0L) + 1

    override suspend fun insert(account: Account): Long {
        val id = nextId++
        items.add(account.copy(id = id))
        return id
    }

    override suspend fun update(account: Account): Int {
        val index = items.indexOfFirst { it.id == account.id }
        if (index < 0) return 0
        items[index] = account
        return 1
    }

    override suspend fun delete(id: Long): Int {
        val removed = items.removeAll { it.id == id }
        return if (removed) 1 else 0
    }

    override suspend fun getAll(): List<Account> = items.sortedBy { it.name }

    override suspend fun getById(id: Long): Account? =
        items.firstOrNull { it.id == id }
}
