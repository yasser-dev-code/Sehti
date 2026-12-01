package com.yasserdev.sehti.domain.model

import java.math.BigDecimal
import java.math.RoundingMode

enum class GlucoseUnit(val symbol: String) {
    MG_DL("mg/dL"),
    G_L("g/L"),
    MMOL_L("mmol/L"),
}

enum class MeasurementContext {
    FASTING,
    BEFORE_MEAL,
    AFTER_MEAL,
    BEDTIME,
    OTHER,
}

data class BloodGlucoseEntry(
    val id: Long = 0,
    val measuredAt: Long,
    val valueMgDl: Double,
    val context: MeasurementContext,
    val notes: String,
)

data class GlucoseTargetRange(
    val lowerMgDl: Double,
    val upperMgDl: Double,
) {
    init {
        require(isValid(lowerMgDl, upperMgDl)) { "A glucose target must be finite, positive, and ordered." }
    }

    fun contains(valueMgDl: Double): Boolean = valueMgDl in lowerMgDl..upperMgDl

    companion object {
        fun fromOrNull(lowerMgDl: Double?, upperMgDl: Double?): GlucoseTargetRange? =
            if (lowerMgDl != null && upperMgDl != null && isValid(lowerMgDl, upperMgDl)) {
                GlucoseTargetRange(lowerMgDl, upperMgDl)
            } else {
                null
            }

        private fun isValid(lowerMgDl: Double, upperMgDl: Double): Boolean =
            lowerMgDl.isFinite() &&
                upperMgDl.isFinite() &&
                lowerMgDl > 0.0 &&
                upperMgDl > lowerMgDl
    }
}

object GlucoseConverter {
    private const val GLUCOSE_MOLAR_FACTOR = 18.0182

    fun toMgDl(value: Double, unit: GlucoseUnit): Double = when (unit) {
        GlucoseUnit.MG_DL -> value
        GlucoseUnit.G_L -> value * 100.0
        GlucoseUnit.MMOL_L -> value * GLUCOSE_MOLAR_FACTOR
    }

    fun fromMgDl(valueMgDl: Double, unit: GlucoseUnit): Double = when (unit) {
        GlucoseUnit.MG_DL -> valueMgDl
        GlucoseUnit.G_L -> valueMgDl / 100.0
        GlucoseUnit.MMOL_L -> valueMgDl / GLUCOSE_MOLAR_FACTOR
    }

    fun formatted(valueMgDl: Double, unit: GlucoseUnit): String {
        val scale = when (unit) {
            GlucoseUnit.MG_DL -> 0
            GlucoseUnit.G_L -> 2
            GlucoseUnit.MMOL_L -> 1
        }
        return BigDecimal.valueOf(fromMgDl(valueMgDl, unit))
            .setScale(scale, RoundingMode.HALF_UP)
            .stripTrailingZeros()
            .toPlainString()
    }

    fun isValidInput(value: Double): Boolean = value.isFinite() && value > 0.0
}
