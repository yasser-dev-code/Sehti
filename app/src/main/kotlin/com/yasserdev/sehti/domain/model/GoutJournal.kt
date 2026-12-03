package com.yasserdev.sehti.domain.model

import java.math.BigDecimal
import java.math.RoundingMode

enum class UricAcidUnit(val symbol: String) {
    MG_DL("mg/dL"),
    UMOL_L("µmol/L"),
}

object UricAcidConverter {
    // NIST molecular weight: 168.1103 g/mol. Therefore 1 mg/dL = 59.484... µmol/L.
    private const val UMOL_L_PER_MG_DL = 10_000.0 / 168.1103

    fun toMgDl(value: Double, unit: UricAcidUnit): Double = when (unit) {
        UricAcidUnit.MG_DL -> value
        UricAcidUnit.UMOL_L -> value / UMOL_L_PER_MG_DL
    }

    fun fromMgDl(valueMgDl: Double, unit: UricAcidUnit): Double = when (unit) {
        UricAcidUnit.MG_DL -> valueMgDl
        UricAcidUnit.UMOL_L -> valueMgDl * UMOL_L_PER_MG_DL
    }

    fun formatted(valueMgDl: Double, unit: UricAcidUnit): String {
        val scale = when (unit) {
            UricAcidUnit.MG_DL -> 2
            UricAcidUnit.UMOL_L -> 0
        }
        return BigDecimal.valueOf(fromMgDl(valueMgDl, unit))
            .setScale(scale, RoundingMode.HALF_UP)
            .stripTrailingZeros()
            .toPlainString()
    }

    fun isValidInput(value: Double): Boolean = value.isFinite() && value > 0.0
}

data class GoutFlareEntry(
    val id: Long = 0,
    val startedAt: Long,
    val affectedJoint: String,
    val painSeverity: Int,
    val hasSwelling: Boolean,
    val notes: String,
) {
    init {
        require(affectedJoint.isNotBlank()) { "An affected joint is required." }
        require(painSeverity in PAIN_RANGE) { "Pain severity must be between 0 and 10." }
    }

    companion object {
        val PAIN_RANGE = 0..10
    }
}

data class UricAcidEntry(
    val id: Long = 0,
    val measuredAt: Long,
    val valueMgDl: Double,
    val notes: String,
) {
    init {
        require(isValidValue(valueMgDl)) { "A uric-acid value must be finite and positive." }
    }

    companion object {
        fun isValidValue(valueMgDl: Double): Boolean = UricAcidConverter.isValidInput(valueMgDl)
    }
}
