package com.budvigo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.budvigo.app.domain.repository.AccountRepository
import com.budvigo.app.domain.repository.TransactionRepository
import com.budvigo.app.ui.screens.AccountFormScreen
import com.budvigo.app.ui.screens.AccountsScreen
import com.budvigo.app.ui.screens.FinanceHomeScreen
import com.budvigo.app.ui.screens.TransactionFormScreen
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var transactionRepository: TransactionRepository

    @Inject
    lateinit var accountRepository: AccountRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val scope = rememberCoroutineScope()

            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = "home"
                    ) {
                        composable(route = "home") {
                            FinanceHomeScreen(
                                navigateToAddTransaction = { navController.navigate("addTransaction") },
                                navigateToAccounts = { navController.navigate("accounts") }
                            )
                        }

                        composable(route = "accounts") {
                            AccountsScreen(
                                navigateToAddAccount = { navController.navigate("addAccount") },
                                navigateBack = { navController.popBackStack() }
                            )
                        }

                        composable(route = "addTransaction") {
                            TransactionFormScreen(
                                onSubmit = { transaction ->
                                    scope.launch {
                                        transactionRepository.insert(transaction)
                                        navController.popBackStack()
                                    }
                                },
                                navigateBack = { navController.popBackStack() }
                            )
                        }

                        composable(route = "addAccount") {
                            AccountFormScreen(
                                onSubmit = { account ->
                                    scope.launch {
                                        accountRepository.insert(account)
                                        navController.popBackStack()
                                    }
                                },
                                navigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
