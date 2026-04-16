package com.romana.travelcompanion

import org.junit.Assert.*
import org.junit.Test

class ValidationHelperTest {

    private val cat = ConversionEngine.Category.CURRENCY
    private val fuel = ConversionEngine.Category.FUEL
    private val temp = ConversionEngine.Category.TEMPERATURE

    @Test fun `empty string returns Error`() {
        val result = ValidationHelper.validate(cat, "USD", "AUD", "")
        assertTrue(result is ValidationHelper.Result.Error)
    }

    @Test fun `blank string returns Error`() {
        val result = ValidationHelper.validate(cat, "USD", "AUD", "   ")
        assertTrue(result is ValidationHelper.Result.Error)
    }

    @Test fun `non-numeric string returns Error`() {
        val result = ValidationHelper.validate(cat, "USD", "AUD", "abc")
        assertTrue(result is ValidationHelper.Result.Error)
    }

    @Test fun `identity conversion returns Identity`() {
        val result = ValidationHelper.validate(cat, "USD", "USD", "100")
        assertTrue(result is ValidationHelper.Result.Identity)
        assertEquals(100.0, (result as ValidationHelper.Result.Identity).value, 0.001)
    }

    @Test fun `negative fuel value returns Error`() {
        val result = ValidationHelper.validate(fuel, "mpg", "km/L", "-5")
        assertTrue(result is ValidationHelper.Result.Error)
    }

    @Test fun `negative temperature is valid for Celsius`() {
        val result = ValidationHelper.validate(temp, "Celsius", "Fahrenheit", "-10")
        assertTrue(result is ValidationHelper.Result.Success)
    }

    @Test fun `negative Kelvin returns Error`() {
        val result = ValidationHelper.validate(temp, "Kelvin", "Celsius", "-1")
        assertTrue(result is ValidationHelper.Result.Error)
    }

    @Test fun `valid numeric input returns Success`() {
        val result = ValidationHelper.validate(cat, "USD", "AUD", "250.5")
        assertTrue(result is ValidationHelper.Result.Success)
        assertEquals(250.5, (result as ValidationHelper.Result.Success).value, 0.001)
    }
}
