package com.romana.travelcompanion

/**
 * Pure conversion engine — no Android dependencies.
 * All conversion factors taken from Task 2.1 specification (2026 fixed rates).
 */
object ConversionEngine {

    // ── Currency (all via USD base) ──────────────────────────────────────────
    private val currencyToUSD = mapOf(
        "USD" to 1.0,
        "AUD" to 1.0 / 1.55,
        "EUR" to 1.0 / 0.92,
        "JPY" to 1.0 / 148.50,
        "GBP" to 1.0 / 0.78
    )
    private val currencyFromUSD = mapOf(
        "USD" to 1.0,
        "AUD" to 1.55,
        "EUR" to 0.92,
        "JPY" to 148.50,
        "GBP" to 0.78
    )

    // ── Fuel & Distance ──────────────────────────────────────────────────────
    // Normalise everything to a common base unit per pair.
    // mpg ↔ km/L  (base: mpg)
    private const val MPG_TO_KML = 0.425          // 1 mpg = 0.425 km/L
    // US Gallon ↔ Litre  (base: gallon)
    private const val GAL_TO_L   = 3.785          // 1 US gal = 3.785 L
    // Nautical Mile ↔ Kilometre  (base: nautical mile)
    private const val NM_TO_KM   = 1.852          // 1 nmi = 1.852 km

    enum class Category { CURRENCY, FUEL, TEMPERATURE }

    /**
     * Convert [value] from [from] unit to [to] unit within [category].
     * @throws IllegalArgumentException for unknown unit pairs.
     */
    fun convert(category: Category, from: String, to: String, value: Double): Double {
        return when (category) {
            Category.CURRENCY    -> convertCurrency(from, to, value)
            Category.FUEL        -> convertFuel(from, to, value)
            Category.TEMPERATURE -> convertTemperature(from, to, value)
        }
    }

    private fun convertCurrency(from: String, to: String, value: Double): Double {
        val inUSD = value / (currencyFromUSD[from] ?: error("Unknown currency: $from"))
        // currencyToUSD[from] is the inverse, so: value in USD * toRate
        return inUSD * (currencyFromUSD[to] ?: error("Unknown currency: $to"))
    }

    private fun convertFuel(from: String, to: String, value: Double): Double {
        return when ("$from→$to") {
            "mpg→km/L"         -> value * MPG_TO_KML
            "km/L→mpg"         -> value / MPG_TO_KML
            "US Gallon→Litre"  -> value * GAL_TO_L
            "Litre→US Gallon"  -> value / GAL_TO_L
            "Nautical Mile→Kilometre" -> value * NM_TO_KM
            "Kilometre→Nautical Mile" -> value / NM_TO_KM
            else               -> error("Unknown fuel conversion: $from → $to")
        }
    }

    /**
     * Temperature conversions per Task 2.1 spec.
     */
    private fun convertTemperature(from: String, to: String, value: Double): Double {
        return when ("$from→$to") {
            "Celsius→Fahrenheit" -> (value * 1.8) + 32.0
            "Fahrenheit→Celsius" -> (value - 32.0) / 1.8
            "Celsius→Kelvin"     -> value + 273.15
            "Kelvin→Celsius"     -> value - 273.15
            "Fahrenheit→Kelvin"  -> ((value - 32.0) / 1.8) + 273.15
            "Kelvin→Fahrenheit"  -> ((value - 273.15) * 1.8) + 32.0
            else                 -> error("Unknown temperature conversion: $from → $to")
        }
    }
}
