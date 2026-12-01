package com.yasserdev.sehti.domain.export

import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import java.time.Instant

object GlucoseCsvExporter {
    private const val HEADER = "id,measured_at_utc,value_mg_dl,measurement_context,notes"

    fun create(entries: List<BloodGlucoseEntry>): String = buildString {
        append('\uFEFF')
        appendLine(HEADER)
        entries.sortedBy { it.measuredAt }.forEach { entry ->
            append(entry.id)
            append(',')
            append(csvCell(Instant.ofEpochMilli(entry.measuredAt).toString()))
            append(',')
            append(entry.valueMgDl)
            append(',')
            append(csvCell(entry.context.name))
            append(',')
            appendLine(csvCell(entry.notes))
        }
    }

    private fun csvCell(raw: String): String {
        val spreadsheetSafe = if (raw.firstOrNull() in setOf('=', '+', '-', '@')) "'$raw" else raw
        return "\"${spreadsheetSafe.replace("\"", "\"\"")}\""
    }
}
