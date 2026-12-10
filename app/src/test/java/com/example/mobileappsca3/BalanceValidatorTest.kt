package com.example.mobileappsca3

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BalanceValidatorTest {
    @Test
    fun acceptsPositiveBalances() {
        assertTrue(BalanceValidator.isValidBalance("100"))
        assertTrue(BalanceValidator.isValidBalance("100.50"))
        assertTrue(BalanceValidator.isValidBalance("0.01"))
    }

    @Test
    fun rejectsZeroBalances() {
        assertFalse(BalanceValidator.isValidBalance("0"))
        assertFalse(BalanceValidator.isValidBalance("0.00"))
        assertFalse(BalanceValidator.isValidBalance("-0.0"))
    }

    @Test
    fun rejectsNegativeBalances() {
        assertFalse(BalanceValidator.isValidBalance("-1"))
        assertFalse(BalanceValidator.isValidBalance("-50.25"))
    }

    @Test
    fun rejectsNonNumericBalances() {
        assertFalse(BalanceValidator.isValidBalance("abc"))
        assertFalse(BalanceValidator.isValidBalance("100 euro"))
    }

    @Test
    fun rejectsBlankBalances() {
        assertFalse(BalanceValidator.isValidBalance(""))
        assertFalse(BalanceValidator.isValidBalance("   "))
    }

    @Test
    fun rejectsNonFiniteNumbers() {
        for (value in listOf("NaN", "Infinity", "-Infinity", "1e309")) {
            assertFalse("Should reject $value", BalanceValidator.isValidBalance(value))
        }
    }

    @Test
    fun respectsTheConfiguredMaximum() {
        assertTrue(BalanceValidator.isValidBalance("1000000000"))
        assertFalse(BalanceValidator.isValidBalance("1000000000.01"))
    }

    @Test
    fun acceptsSurroundingSpaces() {
        assertTrue(BalanceValidator.isValidBalance(" 25.50 "))
    }
}