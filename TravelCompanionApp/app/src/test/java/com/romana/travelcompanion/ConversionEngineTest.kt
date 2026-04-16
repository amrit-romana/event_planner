package com.romana.travelcompanion

import org.junit.Assert.*
import org.junit.Test

class ConversionEngineTest {

    // ── Currency ─────────────────────────────────────────────────────────────

    @Test fun `USD to AUD`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.CURRENCY, "USD", "AUD", 100.0)
        assertEquals(155.0, result, 0.001)
    }

    @Test fun `AUD to USD round trip`() {
        val toUSD = ConversionEngine.convert(ConversionEngine.Category.CURRENCY, "AUD", "USD", 155.0)
        assertEquals(100.0, toUSD, 0.001)
    }

    @Test fun `USD to JPY`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.CURRENCY, "USD", "JPY", 1.0)
        assertEquals(148.50, result, 0.001)
    }

    @Test fun `USD to EUR`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.CURRENCY, "USD", "EUR", 1.0)
        assertEquals(0.92, result, 0.001)
    }

    @Test fun `USD to GBP`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.CURRENCY, "USD", "GBP", 1.0)
        assertEquals(0.78, result, 0.001)
    }

    // ── Fuel & Distance ──────────────────────────────────────────────────────

    @Test fun `mpg to km per L`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.FUEL, "mpg", "km/L", 30.0)
        assertEquals(12.75, result, 0.001)
    }

    @Test fun `km per L to mpg`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.FUEL, "km/L", "mpg", 12.75)
        assertEquals(30.0, result, 0.01)
    }

    @Test fun `US Gallon to Litre`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.FUEL, "US Gallon", "Litre", 1.0)
        assertEquals(3.785, result, 0.001)
    }

    @Test fun `Nautical Mile to Kilometre`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.FUEL, "Nautical Mile", "Kilometre", 1.0)
        assertEquals(1.852, result, 0.001)
    }

    // ── Temperature ──────────────────────────────────────────────────────────

    @Test fun `0 Celsius to Fahrenheit is 32`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.TEMPERATURE, "Celsius", "Fahrenheit", 0.0)
        assertEquals(32.0, result, 0.001)
    }

    @Test fun `100 Celsius to Fahrenheit is 212`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.TEMPERATURE, "Celsius", "Fahrenheit", 100.0)
        assertEquals(212.0, result, 0.001)
    }

    @Test fun `32 Fahrenheit to Celsius is 0`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.TEMPERATURE, "Fahrenheit", "Celsius", 32.0)
        assertEquals(0.0, result, 0.001)
    }

    @Test fun `0 Celsius to Kelvin is 273_15`() {
        val result = ConversionEngine.convert(ConversionEngine.Category.TEMPERATURE, "Celsius", "Kelvin", 0.0)
        assertEquals(273.15, result, 0.001)
    }
}
