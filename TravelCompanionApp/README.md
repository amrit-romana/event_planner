# Travel Companion App

A native Android app (Kotlin, minSdk 24) that helps international travellers convert Currency, Fuel Efficiency, and Temperature values — built for Deakin University SIT708 Task 2.1.

## Features
- 💱 **Currency** — USD ↔ AUD, EUR, JPY, GBP (2026 fixed rates)
- ⛽ **Fuel & Distance** — mpg ↔ km/L, US Gallon ↔ Litre, Nautical Mile ↔ Kilometre
- 🌡 **Temperature** — Celsius ↔ Fahrenheit ↔ Kelvin
- ✅ **Robust validation** — empty input, non-numeric, identity conversions, negative fuel values

## Conversion Rates (Task 2.1 Fixed Rates)
| Pair | Factor |
|------|--------|
| 1 USD = | 1.55 AUD |
| 1 USD = | 0.92 EUR |
| 1 USD = | 148.50 JPY |
| 1 USD = | 0.78 GBP |
| 1 mpg = | 0.425 km/L |
| 1 US Gallon = | 3.785 Litres |
| 1 Nautical Mile = | 1.852 km |

## Project Structure
```
app/src/main/java/com/romana/travelcompanion/
├── MainActivity.kt        # UI controller
├── ConversionEngine.kt    # All conversion logic (pure Kotlin)
└── ValidationHelper.kt    # Input validation (sealed Result type)

app/src/test/java/com/romana/travelcompanion/
└── ConversionEngineTest.kt  # JUnit unit tests

app/src/main/res/
├── layout/activity_main.xml
├── values/colors.xml · strings.xml · themes.xml
└── drawable/spinner_bg.xml · input_bg.xml · error_bg.xml
```

## Setup
1. Open in Android Studio Hedgehog or newer
2. Sync Gradle (`File > Sync Project with Gradle Files`)
3. Run on emulator/device (API 24+)

## Running Tests
```bash
./gradlew test
```
