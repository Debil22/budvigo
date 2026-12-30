package com.budvigo.app.ui.ViewModels

import com.budvigo.app.MainDispatcherRule
import com.budvigo.app.domain.model.Transaction
import com.budvigo.app.domain.repository.TransactionRepository
import java.time.LocalDate
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FinanceViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `initial refresh calculates income expense and balance`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeTransactionRepository(
                listOf(
                    transaction(1, "Salary", 1000.0, Transaction.Type.INCOME),
                    transaction(2, "Coffee", 250.0, Transaction.Type.EXPENSE),
                    transaction(3, "Books", 100.0, Transaction.Type.EXPENSE)
                )
            )

            val viewModel = FinanceViewModel(repository)
            advanceUntilIdle()

            assertEquals(3, viewModel.transactions.value.size)
            assertEquals(1000.0, viewModel.totalIncome.value, 0.001)
            assertEquals(350.0, viewModel.totalExpense.value, 0.001)
            assertEquals(650.0, viewModel.balance.value, 0.001)
        }

    @Test
    fun `insert persists a transaction and recalculates totals`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeTransactionRepository()
            val viewModel = FinanceViewModel(repository)
            advanceUntilIdle()

            viewModel.insert(transaction(0, "Salary", 5000.0, Transaction.Type.INCOME))
            advanceUntilIdle()
            viewModel.insert(transaction(0, "Rent", 1200.0, Transaction.Type.EXPENSE))
            advanceUntilIdle()

            assertEquals(2, repository.items.size)
            assertEquals(5000.0, viewModel.totalIncome.value, 0.001)
            assertEquals(1200.0, viewModel.totalExpense.value, 0.001)
            assertEquals(3800.0, viewModel.balance.value, 0.001)
        }

    @Test
    fun `deleteTransaction removes the transaction and recalculates totals`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeTransactionRepository(
                listOf(
                    transaction(1, "Salary", 1000.0, Transaction.Type.INCOME),
                    transaction(2, "Coffee", 250.0, Transaction.Type.EXPENSE)
                )
            )
            val viewModel = FinanceViewModel(repository)
            advanceUntilIdle()

            viewModel.deleteTransaction(2)
            advanceUntilIdle()

            assertEquals(listOf(1L), repository.items.map { it.id })
            assertEquals(1, viewModel.transactions.value.size)
            assertEquals(0.0, viewModel.totalExpense.value, 0.001)
            assertEquals(1000.0, viewModel.balance.value, 0.001)
        }

    @Test
    fun `refreshData picks up transactions added outside the view model`() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeTransactionRepository()
            val viewModel = FinanceViewModel(repository)
            advanceUntilIdle()
            assertTrue(viewModel.transactions.value.isEmpty())

            repository.items.add(transaction(10, "Gift", 700.0, Transaction.Type.INCOME))
            viewModel.refreshData()
            advanceUntilIdle()

            assertEquals(1, viewModel.transactions.value.size)
            assertEquals(700.0, viewModel.balance.value, 0.001)
        }

    private fun transaction(
        id: Long,
        description: String,
        amount: Double,
        type: Transaction.Type
    ) = Transaction(
        id = id,
        description = description,
        amount = amount,
        type = type,
        date = LocalDate.of(2026, 12, 30)
    )
}

private class FakeTransactionRepository(
    initial: List<Transaction> = emptyList()
) : TransactionRepository {

    val items: MutableList<Transaction> = initial.toMutableList()
    private var nextId: Long = (items.maxOfOrNull { it.id } ?: 0L) + 1

    override suspend fun insert(transaction: Transaction): Long {
        val id = nextId++
        items.add(transaction.copy(id = id))
        return id
    }

    override suspend fun update(transaction: Transaction): Int {
        val index = items.indexOfFirst { it.id == transaction.id }
        if (index < 0) return 0
        items[index] = transaction
        return 1
    }

    override suspend fun delete(id: Long): Int {
        val removed = items.removeAll { it.id == id }
        return if (removed) 1 else 0
    }

    override suspend fun getAll(): List<Transaction> =
        items.sortedWith(
            compareByDescending<Transaction> { it.date }.thenByDescending { it.id }
        )

    override suspend fun getById(id: Long): Transaction? =
        items.firstOrNull { it.id == id }
}
