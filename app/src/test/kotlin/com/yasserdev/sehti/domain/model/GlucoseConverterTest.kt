package com.yasserdev.sehti.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GlucoseConverterTest {
    @Test
    fun convertsMgDlAndGLBothWays() {
        assertEquals(100.0, GlucoseConverter.toMgDl(1.0, GlucoseUnit.G_L), 0.0001)
        assertEquals(1.0, GlucoseConverter.fromMgDl(100.0, GlucoseUnit.G_L), 0.0001)
    }

    @Test
    fun convertsMgDlAndMmolLUsingGlucoseMolarMass() {
        assertEquals(180.182, GlucoseConverter.toMgDl(10.0, GlucoseUnit.MMOL_L), 0.0001)
        assertEquals(10.0, GlucoseConverter.fromMgDl(180.182, GlucoseUnit.MMOL_L), 0.0001)
    }

    @Test
    fun conversionRoundTripPreservesValue() {
        GlucoseUnit.entries.forEach { unit ->
            val original = 123.45
            val converted = GlucoseConverter.fromMgDl(original, unit)
            assertEquals(original, GlucoseConverter.toMgDl(converted, unit), 0.000001)
        }
    }

    @Test
    fun inputValidationAcceptsOnlyFinitePositiveValues() {
        assertTrue(GlucoseConverter.isValidInput(1.0))
        assertFalse(GlucoseConverter.isValidInput(0.0))
        assertFalse(GlucoseConverter.isValidInput(-1.0))
        assertFalse(GlucoseConverter.isValidInput(Double.NaN))
        assertFalse(GlucoseConverter.isValidInput(Double.POSITIVE_INFINITY))
    }
}
