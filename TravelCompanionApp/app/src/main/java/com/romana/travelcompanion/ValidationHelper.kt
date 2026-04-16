package com.romana.travelcompanion

/**
 * Validates user input before conversion is attempted.
 * Returns a sealed Result so MainActivity can handle Success vs Error cleanly.
 */
object ValidationHelper {

    sealed class Result {
        data class Success(val value: Double) : Result()
        data class Error(val message: String) : Result()
        data class Identity(val value: Double) : Result()   // same unit selected
    }

    /**
     * Fuel efficiency and distance values must be non-negative.
     */
    private val FUEL_UNITS = setOf("mpg", "km/L", "US Gallon", "Litre", "Nautical Mile", "Kilometre")

    fun validate(
        category: ConversionEngine.Category,
        from: String,
        to: String,
        rawInput: String
    ): Result {
        // 1. Empty input check
        if (rawInput.isBlank()) {
            return Result.Error("Please enter a value to convert.")
        }

        // 2. Numeric check
        val value = rawInput.trim().toDoubleOrNull()
            ?: return Result.Error("\"${rawInput.trim()}\" is not a valid number.")

        // 3. Identity conversion (same unit selected)
        if (from == to) {
            return Result.Identity(value)
        }

        // 4. Negative-value guard for fuel & distance
        if (category == ConversionEngine.Category.FUEL && value < 0) {
            return Result.Error("Fuel and distance values cannot be negative.")
        }

        // 5. Absolute-zero guard for temperature in Kelvin
        if (category == ConversionEngine.Category.TEMPERATURE && from == "Kelvin" && value < 0) {
            return Result.Error("Kelvin cannot be below 0 (absolute zero).")
        }

        return Result.Success(value)
    }
}
