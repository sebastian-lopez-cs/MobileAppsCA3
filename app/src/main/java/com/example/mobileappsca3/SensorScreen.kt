package com.example.mobileappsca3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Locale

@Composable
fun SensorScreen(viewModel: SensorViewModel, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Accelerometer", style = MaterialTheme.typography.headlineMedium)
        }
        item {
            Text("Live X-axis acceleration, including gravity. Tilt the device to change the value.")
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("Live reading", style = MaterialTheme.typography.titleMedium)
                    val live = viewModel.liveValue
                    Text(
                        text = if (!viewModel.isAvailable) {
                            "Unavailable"
                        } else if (live == null) {
                            "Waiting..."
                        } else "${formatAcceleration(live)} m/s²",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }
        }
        item {
            Button(
                onClick = viewModel::captureReading,
                enabled = viewModel.isAvailable && viewModel.liveValue != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Capture reading")
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("Average of captured readings", style = MaterialTheme.typography.titleMedium)
                    val average = viewModel.average
                    Text(
                        text = if (average == null) "No readings captured" else "${formatAcceleration(average)} m/s²",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text("Captured: ${viewModel.readings.size}")
                }
            }
        }
        item {
            OutlinedButton(
                onClick = viewModel::clearReadings,
                enabled = viewModel.readings.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Clear captured readings")
            }
        }
        item {
            Text(
                text = viewModel.message,
                color = if (viewModel.isAvailable) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else MaterialTheme.colorScheme.error
            )
        }
        item {
            Text("Captured readings are kept for the current app session.", style = MaterialTheme.typography.bodySmall)
        }
        if (viewModel.readings.isNotEmpty()) {
            item {
                Text("Captured readings", style = MaterialTheme.typography.titleMedium)
            }
            itemsIndexed(viewModel.readings) { index, value ->
                Text("${index + 1}. ${formatAcceleration(value)} m/s²")
            }
        }
    }
}

private fun formatAcceleration(value: Double): String {
    return String.format(Locale.UK, "%.2f", value)
}
