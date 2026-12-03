package com.yasserdev.sehti.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class GoutJournalTest {
    @Test
    fun flareRequiresJointAndPainSeverityFromZeroToTen() {
        GoutFlareEntry(
            startedAt = 1_000,
            affectedJoint = "Big toe",
            painSeverity = 0,
            hasSwelling = false,
            notes = "",
        )
        GoutFlareEntry(
            startedAt = 2_000,
            affectedJoint = "Ankle",
            painSeverity = 10,
            hasSwelling = true,
            notes = "",
        )

        assertThrows(IllegalArgumentException::class.java) {
            GoutFlareEntry(0, 3_000, "", 5, false, "")
        }
        assertThrows(IllegalArgumentException::class.java) {
            GoutFlareEntry(0, 3_000, "Knee", 11, false, "")
        }
    }

    @Test
    fun uricAcidValueMustBeFiniteAndPositive() {
        assertTrue(UricAcidEntry.isValidValue(6.2))
        assertFalse(UricAcidEntry.isValidValue(0.0))
        assertFalse(UricAcidEntry.isValidValue(Double.NaN))
        assertFalse(UricAcidEntry.isValidValue(Double.POSITIVE_INFINITY))
    }

    @Test
    fun uricAcidUnitsRoundTripThroughNormalizedMgDlStorage() {
        val valueMgDl = UricAcidConverter.toMgDl(357.0, UricAcidUnit.UMOL_L)

        assertEquals(6.0015, valueMgDl, 0.001)
        assertEquals(
            357.0,
            UricAcidConverter.fromMgDl(valueMgDl, UricAcidUnit.UMOL_L),
            0.0001,
        )
        assertEquals("357", UricAcidConverter.formatted(valueMgDl, UricAcidUnit.UMOL_L))
        assertEquals("6", UricAcidConverter.formatted(valueMgDl, UricAcidUnit.MG_DL))
    }
}
