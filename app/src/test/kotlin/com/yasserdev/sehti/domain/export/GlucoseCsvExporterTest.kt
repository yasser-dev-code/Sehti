package com.yasserdev.sehti.domain.export

import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.model.MeasurementContext
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GlucoseCsvExporterTest {
    @Test
    fun exportsNormalizedValueAndIsoTimestamp() {
        val csv = GlucoseCsvExporter.create(
            listOf(
                BloodGlucoseEntry(
                    id = 7,
                    measuredAt = 0,
                    valueMgDl = 123.5,
                    context = MeasurementContext.FASTING,
                    notes = "sample",
                ),
            ),
        )

        assertTrue(csv.startsWith("\uFEFFid,measured_at_utc"))
        assertTrue(csv.contains("1970-01-01T00:00:00Z"))
        assertTrue(csv.contains(",123.5,"))
        assertTrue(csv.contains("\"FASTING\""))
    }

    @Test
    fun escapesQuotesNewlinesAndSpreadsheetFormulas() {
        val csv = GlucoseCsvExporter.create(
            listOf(
                BloodGlucoseEntry(
                    id = 1,
                    measuredAt = 0,
                    valueMgDl = 100.0,
                    context = MeasurementContext.OTHER,
                    notes = "=SUM(1,2)\n\"private\"",
                ),
            ),
        )

        assertTrue(csv.contains("\"'=SUM(1,2)\n\"\"private\"\"\""))
        assertFalse(csv.contains(",=SUM"))
    }
}
