package com.financetracker.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.financetracker.domain.model.Account
import com.financetracker.domain.model.Category
import com.financetracker.domain.model.Transaction
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionFormScreen(
    onSubmit: (Transaction) -> Unit,
    navigateBack: () -> Unit = {}
) {
    var description by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(Transaction.Type.EXPENSE) }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var accountType by remember { mutableStateOf<Account.Type?>(null) }

    val isIncome = type == Transaction.Type.INCOME
    val categories = remember(isIncome) {
        Category.entries.filter { it.isIncome == isIncome }
    }
    val parsedAmount = amount.replace(',', '.').toDoubleOrNull()
    val canSave = description.isNotBlank() && parsedAmount != null && parsedAmount > 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Новая операция") },
                navigationIcon = {
                    TextButton(onClick = navigateBack) { Text("←") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Описание") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Сумма (₽)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = isIncome,
                    onClick = {
                        type = Transaction.Type.INCOME
                        selectedCategory = null
                    },
                    label = { Text("Доход") },
                    modifier = Modifier.weight(1f)
                )
                FilterChip(
                    selected = !isIncome,
                    onClick = {
                        type = Transaction.Type.EXPENSE
                        selectedCategory = null
                    },
                    label = { Text("Расход") },
                    modifier = Modifier.weight(1f)
                )
            }

            Text("Категория", style = MaterialTheme.typography.titleSmall)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(categories, key = { it.name }) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = if (selectedCategory == category) null else category
                        },
                        label = { Text("${category.icon} ${category.title}") }
                    )
                }
            }

            Text("Счёт", style = MaterialTheme.typography.titleSmall)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(Account.Type.entries, key = { it.name }) { account ->
                    FilterChip(
                        selected = accountType == account,
                        onClick = {
                            accountType = if (accountType == account) null else account
                        },
                        label = { Text(account.title) }
                    )
                }
            }

            Button(
                onClick = {
                    val value = amount.replace(',', '.').toDoubleOrNull()
                    if (value != null && description.isNotBlank()) {
                        onSubmit(
                            Transaction(
                                id = 0,
                                description = description.trim(),
                                amount = value,
                                type = type,
                                date = LocalDate.now(),
                                categoryId = selectedCategory?.name,
                                accountType = accountType
                            )
                        )
                    }
                },
                enabled = canSave,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Сохранить")
            }
        }
    }
}
