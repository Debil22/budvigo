package com.financetracker.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountFormScreen(
    account: Account? = null,
    onSubmit: (Account) -> Unit,
    navigateBack: () -> Unit = {}
) {
    var name by remember { mutableStateOf(account?.name ?: "") }
    var balance by remember {
        mutableStateOf(
            account?.balance?.takeIf { it != 0.0 }?.toString() ?: ""
        )
    }
    var type by remember { mutableStateOf(account?.type ?: Account.Type.SAVINGS) }

    val parsedBalance = balance.replace(',', '.').toDoubleOrNull() ?: 0.0
    val canSave = name.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (account == null) "Новый счёт" else "Изменить счёт") },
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
                value = name,
                onValueChange = { name = it },
                label = { Text("Название счёта") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = balance,
                onValueChange = { balance = it },
                label = { Text("Баланс (₽)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Text("Тип счёта", style = MaterialTheme.typography.titleSmall)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Account.Type.entries.forEach { accountType ->
                    FilterChip(
                        selected = type == accountType,
                        onClick = { type = accountType },
                        label = { Text(accountType.title) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Button(
                onClick = {
                    onSubmit(
                        Account(
                            id = account?.id ?: 0,
                            name = name.trim(),
                            type = type,
                            balance = parsedBalance,
                            currency = account?.currency ?: "RUB"
                        )
                    )
                },
                enabled = canSave,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Сохранить")
            }
        }
    }
}
