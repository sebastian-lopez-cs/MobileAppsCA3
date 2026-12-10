package com.example.mobileappsca3

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

class AccelerometerReader(
    context: Context,
    private val onValue: (Float) -> Unit,
    private val onAvailability: (Boolean) -> Unit
) : SensorEventListener {
    private val manager = context.applicationContext
        .getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val accelerometer = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    fun start() {
        val sensor = accelerometer
        if (sensor == null) {
            onAvailability(false)
            return
        }

        val registered = manager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_UI)
        onAvailability(registered)
    }

    fun stop() {
        manager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type == Sensor.TYPE_ACCELEROMETER && event.values.isNotEmpty()) {
            // Index 0 is acceleration along the device's X-axis, including gravity.
            onValue(event.values[0])
        }
    }

    override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {
        // This screen does not need a separate calibration action.
    }
}
