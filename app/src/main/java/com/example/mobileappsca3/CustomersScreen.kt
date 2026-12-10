package com.example.mobileappsca3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

@Composable
fun CustomersScreen(viewModel: CustomersViewModel, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Customers", style = MaterialTheme.typography.headlineMedium)
        Text("Add a customer or calculate the balance of all saved customers.")

        CustomerField(
            label = "Customer ID",
            value = viewModel.customerId,
            onValueChange = viewModel::updateId,
            error = viewModel.idError,
            keyboardType = KeyboardType.Number,
            enabled = !viewModel.isBusy
        )
        CustomerField(
            label = "Name",
            value = viewModel.name,
            onValueChange = viewModel::updateName,
            error = viewModel.nameError,
            enabled = !viewModel.isBusy
        )
        CustomerField(
            label = "Location",
            value = viewModel.location,
            onValueChange = viewModel::updateLocation,
            error = viewModel.locationError,
            enabled = !viewModel.isBusy
        )
        CustomerField(
            label = "Balance",
            value = viewModel.balance,
            onValueChange = viewModel::updateBalance,
            error = viewModel.balanceError,
            keyboardType = KeyboardType.Decimal,
            imeAction = ImeAction.Done,
            enabled = !viewModel.isBusy
        )

        Button(
            onClick = viewModel::saveCustomer,
            enabled = viewModel.isConnected && !viewModel.isBusy,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save customer")
        }

        OutlinedButton(
            onClick = viewModel::calculateTotal,
            enabled = viewModel.isConnected && !viewModel.isBusy,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate total balance")
        }

        val total = viewModel.totalBalance
        if (total != null) {
            val currency = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("en-IE"))

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("Total balance", style = MaterialTheme.typography.titleMedium)
                    Text(currency.format(total), style = MaterialTheme.typography.headlineSmall)
                    Text("${viewModel.customerCount} customers")
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (viewModel.isBusy) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            }
            Text(
                text = viewModel.message,
                color = if (viewModel.messageIsError) {
                    MaterialTheme.colorScheme.error
                } else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (!viewModel.isConnected && !viewModel.isBusy) {
            TextButton(onClick = viewModel::connect) {
                Text("Try again")
            }
        }
    }
}

@Composable
private fun CustomerField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    error: String?,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    enabled: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        supportingText = { if (error != null) Text(error) },
        isError = error != null,
        singleLine = true,
        enabled = enabled,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
        modifier = Modifier.fillMaxWidth()
    )
}
