package com.example.mobileappsca3

object BalanceValidator {
    // This limit matches the rule already configured in Firestore.
    const val MAX_BALANCE = 1_000_000_000.0

    fun isValidBalance(input: String): Boolean {
        val balance = input.trim().toDoubleOrNull() ?: return false
        return balance.isFinite() && balance > 0 && balance <= MAX_BALANCE
    }
}
