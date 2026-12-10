package com.example.mobileappsca3

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Source

class CustomerRepository {
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    fun connect(onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        if (auth.currentUser != null) {
            onSuccess()
            return
        }

        auth.signInAnonymously()
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { error -> onError(error) }
    }

    fun saveCustomer(
        customer: Customer,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        val document = db.collection("customers").document(customer.id.toString())
        val fields = mapOf(
            "id" to customer.id,
            "name" to customer.name,
            "location" to customer.location,
            "balance" to customer.balance
        )

        // Check and save together so an existing customer is never overwritten.
        db.runTransaction { transaction ->
            if (transaction.get(document).exists()) {
                throw FirebaseFirestoreException(
                    "Customer ID already exists.",
                    FirebaseFirestoreException.Code.ALREADY_EXISTS
                )
            }
            transaction.set(document, fields)
            true
        }
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { error -> onError(error) }
    }

    fun calculateTotal(
        onSuccess: (Double, Int) -> Unit,
        onError: (Exception) -> Unit
    ) {
        // Read the saved records when the user requests the total.
        db.collection("customers").get(Source.SERVER)
            .addOnSuccessListener { documents ->
                var total = 0.0

                for (document in documents) {
                    val number = document.get("balance") as? Number
                    val balance = number?.toDouble()

                    if (balance == null || !balance.isFinite() || balance <= 0) {
                        onError(IllegalStateException("Invalid balance in customer ${document.id}."))
                        return@addOnSuccessListener
                    }
                    total += balance
                }

                onSuccess(total, documents.size())
            }
            .addOnFailureListener { error -> onError(error) }
    }
}
