package com.yasserdev.sehti.domain.export

import com.yasserdev.sehti.domain.model.GoutFlareEntry
import com.yasserdev.sehti.domain.model.UricAcidEntry
import java.time.Instant

object GoutCsvExporter {
    private const val HEADER =
        "record_type,id,occurred_at_utc,affected_joint,pain_severity,has_swelling,value_mg_dl,notes"

    fun create(
        flares: List<GoutFlareEntry>,
        uricAcidReadings: List<UricAcidEntry>,
    ): String = buildString {
        append('\uFEFF')
        appendLine(HEADER)
        val rows = buildList {
            flares.forEach { add(ExportRow.Flare(it)) }
            uricAcidReadings.forEach { add(ExportRow.UricAcid(it)) }
        }.sortedWith(compareBy<ExportRow> { it.occurredAt }.thenBy { it.id })

        rows.forEach { row ->
            when (row) {
                is ExportRow.Flare -> appendFlare(row.entry)
                is ExportRow.UricAcid -> appendUricAcid(row.entry)
            }
        }
    }

    private fun StringBuilder.appendFlare(entry: GoutFlareEntry) {
        append("GOUT_FLARE,")
        append(entry.id)
        append(',')
        append(csvCell(Instant.ofEpochMilli(entry.startedAt).toString()))
        append(',')
        append(csvCell(entry.affectedJoint))
        append(',')
        append(entry.painSeverity)
        append(',')
        append(entry.hasSwelling)
        append(",,")
        appendLine(csvCell(entry.notes))
    }

    private fun StringBuilder.appendUricAcid(entry: UricAcidEntry) {
        append("URIC_ACID,")
        append(entry.id)
        append(',')
        append(csvCell(Instant.ofEpochMilli(entry.measuredAt).toString()))
        append(",,,,")
        append(entry.valueMgDl)
        append(',')
        appendLine(csvCell(entry.notes))
    }

    private fun csvCell(raw: String): String {
        val spreadsheetSafe = if (raw.firstOrNull() in setOf('=', '+', '-', '@')) "'$raw" else raw
        return "\"${spreadsheetSafe.replace("\"", "\"\"")}\""
    }

    private sealed interface ExportRow {
        val occurredAt: Long
        val id: Long

        data class Flare(val entry: GoutFlareEntry) : ExportRow {
            override val occurredAt: Long = entry.startedAt
            override val id: Long = entry.id
        }

        data class UricAcid(val entry: UricAcidEntry) : ExportRow {
            override val occurredAt: Long = entry.measuredAt
            override val id: Long = entry.id
        }
    }
}
