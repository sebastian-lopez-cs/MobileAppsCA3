package com.example.mobileappsca3

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SensorViewModel : ViewModel() {
    private val capturedReadings = mutableStateListOf<Double>()
    val readings: List<Double>
        get() = capturedReadings

    var liveValue by mutableStateOf<Double?>(null)
        private set
    var average by mutableStateOf<Double?>(null)
        private set
    var isAvailable by mutableStateOf(true)
        private set
    var message by mutableStateOf("Waiting for a sensor reading...")
        private set

    fun setAvailability(available: Boolean) {
        isAvailable = available
        liveValue = null
        message = if (available) {
            "Waiting for a sensor reading..."
        } else {
            "No accelerometer is available on this device."
        }
    }

    fun updateReading(value: Float) {
        if (!value.isFinite()) return

        val firstReading = liveValue == null
        liveValue = value.toDouble()
        if (firstReading) message = "Ready to capture."
    }

    fun pauseSensor() {
        liveValue = null
        message = "Sensor paused."
    }

    fun captureReading() {
        if (!isAvailable) return
        val value = liveValue ?: return

        // Only button presses add a value to the collection.
        capturedReadings.add(value)
        average = capturedReadings.average()
        message = "Reading ${capturedReadings.size} captured."
    }

    fun clearReadings() {
        capturedReadings.clear()
        average = null
        message = "Captured readings cleared."
    }
}
