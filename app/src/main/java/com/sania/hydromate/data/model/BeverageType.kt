package com.sania.hydromate.data.model

import com.sania.hydromate.R

enum class BeverageType(
    val displayName: String,
    val hydrationFactor: Float,
    val iconRes: Int
) {
    WATER("Water", 1.0f, R.drawable.ic_water_drop),
    COFFEE("Coffee", 0.85f, R.drawable.ic_coffee),
    TEA("Tea", 0.9f, R.drawable.ic_tea),
    JUICE("Juice", 0.85f, R.drawable.ic_cup),
    SODA("Soda", 0.7f, R.drawable.ic_bottle);

    companion object {
        fun fromString(name: String?): BeverageType {
            return entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: WATER
        }
    }
}
