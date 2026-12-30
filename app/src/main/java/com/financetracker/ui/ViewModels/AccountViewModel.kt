package com.financetracker.ui.ViewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.financetracker.domain.model.Account
import com.financetracker.domain.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val repository: AccountRepository
) : ViewModel() {

    private val _accounts = MutableStateFlow<List<Account>>(emptyList())
    val accounts: StateFlow<List<Account>> = _accounts.asStateFlow()

    private val _totalBalance = MutableStateFlow(0.0)
    val totalBalance: StateFlow<Double> = _totalBalance.asStateFlow()

    init {
        refreshAccounts()
    }

    fun refreshAccounts() {
        viewModelScope.launch {
            val accounts = repository.getAll()
            _accounts.value = accounts
            _totalBalance.value = accounts.sumOf { it.balance }
        }
    }

    fun addAccount(account: Account) {
        viewModelScope.launch {
            repository.insert(account)
            refreshAccounts()
        }
    }

    fun updateAccount(account: Account) {
        viewModelScope.launch {
            repository.update(account)
            refreshAccounts()
        }
    }

    fun deleteAccount(id: Long) {
        viewModelScope.launch {
            repository.delete(id)
            refreshAccounts()
        }
    }
}
