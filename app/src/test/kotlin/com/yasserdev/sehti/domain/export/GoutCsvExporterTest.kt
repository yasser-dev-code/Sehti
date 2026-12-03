package com.yasserdev.sehti.domain.export

import com.yasserdev.sehti.domain.model.GoutFlareEntry
import com.yasserdev.sehti.domain.model.UricAcidEntry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GoutCsvExporterTest {
    @Test
    fun exportsBothRecordTypesChronologicallyWithNormalizedUricAcid() {
        val csv = GoutCsvExporter.create(
            flares = listOf(
                GoutFlareEntry(
                    id = 2,
                    startedAt = 2_000,
                    affectedJoint = "Big toe",
                    painSeverity = 8,
                    hasSwelling = true,
                    notes = "flare",
                ),
            ),
            uricAcidReadings = listOf(
                UricAcidEntry(
                    id = 1,
                    measuredAt = 1_000,
                    valueMgDl = 6.2,
                    notes = "lab",
                ),
            ),
        )

        val lines = csv.removePrefix("\uFEFF").lines().filter { it.isNotEmpty() }
        assertEquals(3, lines.size)
        assertTrue(lines[0].startsWith("record_type,id,occurred_at_utc"))
        assertTrue(lines[1].startsWith("URIC_ACID,1,"))
        assertTrue(lines[1].contains(",6.2,\"lab\""))
        assertTrue(lines[2].startsWith("GOUT_FLARE,2,"))
        assertTrue(lines[2].contains("\"Big toe\",8,true,,\"flare\""))
    }

    @Test
    fun escapesQuotesNewlinesAndSpreadsheetFormulasInUserText() {
        val csv = GoutCsvExporter.create(
            flares = listOf(
                GoutFlareEntry(
                    id = 1,
                    startedAt = 0,
                    affectedJoint = "=CMD()",
                    painSeverity = 5,
                    hasSwelling = false,
                    notes = "+private\n\"note\"",
                ),
            ),
            uricAcidReadings = emptyList(),
        )

        assertTrue(csv.contains("\"'=CMD()\""))
        assertTrue(csv.contains("\"'+private\n\"\"note\"\"\""))
        assertFalse(csv.contains(",=CMD"))
        assertFalse(csv.contains(",+private"))
    }
}
