package com.example.mobileappsca3

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestoreException

class CustomersViewModel : ViewModel() {
    private val repository = CustomerRepository()

    var customerId by mutableStateOf("")
        private set
    var name by mutableStateOf("")
        private set
    var location by mutableStateOf("")
        private set
    var balance by mutableStateOf("")
        private set

    var idError by mutableStateOf<String?>(null)
        private set
    var nameError by mutableStateOf<String?>(null)
        private set
    var locationError by mutableStateOf<String?>(null)
        private set
    var balanceError by mutableStateOf<String?>(null)
        private set

    var isConnected by mutableStateOf(false)
        private set
    var isBusy by mutableStateOf(false)
        private set
    var message by mutableStateOf("Connecting...")
        private set
    var messageIsError by mutableStateOf(false)
        private set
    var totalBalance by mutableStateOf<Double?>(null)
        private set
    var customerCount by mutableStateOf(0)
        private set

    init {
        connect()
    }

    fun updateId(value: String) {
        customerId = value
        idError = null
    }

    fun updateName(value: String) {
        name = value
        nameError = null
    }

    fun updateLocation(value: String) {
        location = value
        locationError = null
    }

    fun updateBalance(value: String) {
        balance = value
        balanceError = null
    }

    fun connect() {
        if (isBusy) return

        isBusy = true
        isConnected = false
        message = "Connecting..."
        messageIsError = false

        repository.connect(
            onSuccess = {
                isBusy = false
                isConnected = true
                message = "Ready to add customers."
            },
            onError = { error ->
                isBusy = false
                messageIsError = true
                message = "Could not connect. Check your internet connection and try again."
                Log.e("Customers", "Anonymous sign-in failed", error)
            }
        )
    }

    fun saveCustomer() {
        if (isBusy || !isConnected) return

        val id = customerId.trim().toLongOrNull()
        val cleanName = name.trim()
        val cleanLocation = location.trim()

        idError = if (id == null || id <= 0) "Enter a whole number above 0." else null
        nameError = if (cleanName.isEmpty() || cleanName.length > 100) {
            "Enter a name between 1 and 100 characters."
        } else null
        locationError = if (cleanLocation.isEmpty() || cleanLocation.length > 100) {
            "Enter a location between 1 and 100 characters."
        } else null
        balanceError = if (!BalanceValidator.isValidBalance(balance)) {
            "Enter a positive number up to 1,000,000,000. Use a decimal point."
        } else null

        if (idError != null || nameError != null || locationError != null || balanceError != null) {
            message = "Please check the highlighted fields."
            messageIsError = true
            return
        }

        val customer = Customer(
            id = requireNotNull(id),
            name = cleanName,
            location = cleanLocation,
            balance = balance.trim().toDouble()
        )

        isBusy = true
        message = "Saving customer..."
        messageIsError = false

        repository.saveCustomer(
            customer = customer,
            onSuccess = {
                isBusy = false
                customerId = ""
                name = ""
                location = ""
                balance = ""
                // A previous total becomes outdated after adding a customer.
                totalBalance = null
                customerCount = 0
                message = "Customer saved."
            },
            onError = { error ->
                isBusy = false
                messageIsError = true

                if (error is FirebaseFirestoreException &&
                    error.code == FirebaseFirestoreException.Code.ALREADY_EXISTS
                ) {
                    idError = "This customer ID already exists."
                    message = "Choose a different customer ID."
                } else {
                    message = "Could not save the customer. Check your connection and try again."
                }

                Log.e("Customers", "Saving customer failed", error)
            }
        )
    }

    fun calculateTotal() {
        if (isBusy || !isConnected) return

        isBusy = true
        totalBalance = null
        customerCount = 0
        message = "Calculating total..."
        messageIsError = false

        repository.calculateTotal(
            onSuccess = { total, count ->
                isBusy = false
                totalBalance = total
                customerCount = count
                message = "Total updated."
            },
            onError = { error ->
                isBusy = false
                messageIsError = true
                message = "Could not calculate the total. Check your connection and try again."
                Log.e("Customers", "Calculating total failed", error)
            }
        )
    }
}
