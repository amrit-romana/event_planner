package com.romana.travelcompanion

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.tabs.TabLayout
import com.romana.travelcompanion.ConversionEngine.Category
import com.romana.travelcompanion.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Spinner data per category
    private val currencyUnits = listOf("USD", "AUD", "EUR", "JPY", "GBP")
    private val fuelFromUnits = listOf("mpg", "km/L", "US Gallon", "Litre", "Nautical Mile", "Kilometre")
    private val tempUnits      = listOf("Celsius", "Fahrenheit", "Kelvin")

    private var currentCategory = Category.CURRENCY

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupTabs()
        setupConvertButton()
    }

    // ── Tabs ─────────────────────────────────────────────────────────────────

    private fun setupTabs() {
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("💱 Currency"))
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("⛽ Fuel & Distance"))
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("🌡 Temperature"))

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                when (tab?.position) {
                    0 -> switchCategory(Category.CURRENCY)
                    1 -> switchCategory(Category.FUEL)
                    2 -> switchCategory(Category.TEMPERATURE)
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })

        // Default to currency
        switchCategory(Category.CURRENCY)
    }

    private fun switchCategory(category: Category) {
        currentCategory = category
        clearResult()
        binding.inputValue.text?.clear()

        val units = when (category) {
            Category.CURRENCY    -> currencyUnits
            Category.FUEL        -> fuelFromUnits
            Category.TEMPERATURE -> tempUnits
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, units)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.spinnerFrom.adapter = adapter
        binding.spinnerTo.adapter   = ArrayAdapter(this, android.R.layout.simple_spinner_item, units)
            .also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        // Default "to" to second item to avoid trivial identity on launch
        if (units.size > 1) binding.spinnerTo.setSelection(1)

        // Category-specific card accent colour
        val accentColor = when (category) {
            Category.CURRENCY    -> getColor(R.color.accent_currency)
            Category.FUEL        -> getColor(R.color.accent_fuel)
            Category.TEMPERATURE -> getColor(R.color.accent_temp)
        }
        binding.categoryIndicator.setBackgroundColor(accentColor)
        binding.btnConvert.backgroundTintList = android.content.res.ColorStateList.valueOf(accentColor)
    }

    // ── Convert ──────────────────────────────────────────────────────────────

    private fun setupConvertButton() {
        binding.btnConvert.setOnClickListener {
            performConversion()
        }
    }

    private fun performConversion() {
        val from     = binding.spinnerFrom.selectedItem?.toString() ?: return
        val to       = binding.spinnerTo.selectedItem?.toString() ?: return
        val rawInput = binding.inputValue.text?.toString() ?: ""

        when (val validation = ValidationHelper.validate(currentCategory, from, to, rawInput)) {
            is ValidationHelper.Result.Error -> {
                showError(validation.message)
            }
            is ValidationHelper.Result.Identity -> {
                showResult(
                    "${formatNumber(validation.value)} $from",
                    note = "ℹ️ Same unit selected — no conversion needed."
                )
            }
            is ValidationHelper.Result.Success -> {
                try {
                    val result = ConversionEngine.convert(currentCategory, from, to, validation.value)
                    showResult("${formatNumber(result)} $to")
                } catch (e: Exception) {
                    showError("Conversion error: ${e.message}")
                }
            }
        }
    }

    // ── UI helpers ───────────────────────────────────────────────────────────

    private fun showResult(resultText: String, note: String? = null) {
        binding.tvResult.text       = resultText
        binding.tvResultNote.text   = note ?: ""
        binding.tvResultNote.visibility = if (note != null) View.VISIBLE else View.GONE
        binding.cardResult.visibility = View.VISIBLE
        binding.tvError.visibility  = View.GONE
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        binding.tvError.text        = "⚠️ $message"
        binding.tvError.visibility  = View.VISIBLE
        binding.cardResult.visibility = View.GONE
    }

    private fun clearResult() {
        binding.cardResult.visibility = View.GONE
        binding.tvError.visibility   = View.GONE
    }

    private fun formatNumber(value: Double): String {
        return if (value == kotlin.math.floor(value) && !value.isInfinite()) {
            String.format(Locale.US, "%.0f", value)
        } else {
            String.format(Locale.US, "%.4f", value).trimEnd('0').trimEnd('.')
        }
    }
}
