package com.example.huariquehub_mobile

import com.example.huariquehub_mobile.ui.screens.owner.HuariqueValidator
import org.junit.Assert.*
import org.junit.Test

class HuariqueValidatorTest {

    @Test
    fun validPriceIsAccepted() {
        assertTrue(HuariqueValidator.isValidPrice("15.50"))
    }

    @Test
    fun negativePriceIsRejected() {
        assertFalse(HuariqueValidator.isValidPrice("-15"))
    }

    @Test
    fun nonNumericPriceIsRejected() {
        assertFalse(HuariqueValidator.isValidPrice("abc"))
    }

    @Test
    fun decimalCommaPriceIsAccepted() {
        assertTrue(HuariqueValidator.isValidPrice("15,50"))
    }

    @Test
    fun validPhoneIsAccepted() {
        assertTrue(HuariqueValidator.isValidPhone("+51 987 654 321"))
    }

    @Test
    fun invalidPhoneIsRejected() {
        assertFalse(HuariqueValidator.isValidPhone("123"))
    }

    @Test
    fun validTimeIsAccepted() {
        assertTrue(HuariqueValidator.isValidTime("09:00"))
    }

    @Test
    fun invalidOpeningTimeIsRejected() {
        assertFalse(HuariqueValidator.isValidTime("99:99"))
    }

    @Test
    fun invalidClosingTimeIsRejected() {
        assertFalse(HuariqueValidator.isValidTime("25:00"))
    }

    @Test
    fun noAvailableServiceIsRejected() {
        assertFalse(
            HuariqueValidator.hasAvailableService(false, false, false)
        )
    }

    @Test
    fun oneAvailableServiceIsAccepted() {
        assertTrue(
            HuariqueValidator.hasAvailableService(false, false, true)
        )
    }

    @Test
    fun validFormIsAccepted() {
        assertNull(
            HuariqueValidator.validate(
                name = "Huarique de prueba",
                category = "Pollo",
                district = "Breña",
                price = "15",
                phone = "987654321",
                openAt = "09:00",
                closeAt = "21:00",
                delivery = false,
                takeaway = false,
                dineIn = true
            )
        )
    }
}
