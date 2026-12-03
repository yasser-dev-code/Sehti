package com.yasserdev.sehti.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.export.GoutCsvExporter
import com.yasserdev.sehti.domain.gout.GoutAnalytics
import com.yasserdev.sehti.domain.gout.GoutCalendarDay
import com.yasserdev.sehti.domain.gout.GoutChartPeriod
import com.yasserdev.sehti.domain.model.GoutFlareEntry
import com.yasserdev.sehti.domain.model.UricAcidConverter
import com.yasserdev.sehti.domain.model.UricAcidEntry
import com.yasserdev.sehti.domain.model.UricAcidUnit
import com.yasserdev.sehti.localization.AppStrings
import com.yasserdev.sehti.localization.LocalAppStrings
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@Composable
fun GoutJournalScreen(
    flares: List<GoutFlareEntry>,
    uricAcidReadings: List<UricAcidEntry>,
    language: AppLanguage,
    onAddFlare: (GoutFlareEntry) -> Unit,
    onUpdateFlare: (GoutFlareEntry) -> Unit,
    onDeleteFlare: (GoutFlareEntry) -> Unit,
    onAddUricAcid: (UricAcidEntry) -> Unit,
    onUpdateUricAcid: (UricAcidEntry) -> Unit,
    onDeleteUricAcid: (UricAcidEntry) -> Unit,
    onBack: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val context = LocalContext.current
    var showFlareDialog by remember { mutableStateOf(false) }
    var flareToEdit by remember { mutableStateOf<GoutFlareEntry?>(null) }
    var showUricAcidDialog by remember { mutableStateOf(false) }
    var uricAcidToEdit by remember { mutableStateOf<UricAcidEntry?>(null) }
    var uricAcidUnit by remember { mutableStateOf(UricAcidUnit.MG_DL) }
    var showExportWarning by remember { mutableStateOf(false) }
    var exportMessage by remember { mutableStateOf<String?>(null) }
    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv"),
    ) { uri ->
        if (uri != null) {
            exportMessage = runCatching {
                context.contentResolver.openOutputStream(uri)?.bufferedWriter(Charsets.UTF_8)?.use {
                    it.write(GoutCsvExporter.create(flares, uricAcidReadings))
                } ?: error("The selected export destination could not be opened.")
            }.fold(
                onSuccess = { strings.exportComplete },
                onFailure = { strings.exportFailed },
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.goutJournal, fontWeight = FontWeight.Bold) },
                navigationIcon = { TextButton(onClick = onBack) { Text(strings.back) } },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text(strings.goutJournalSubtitle, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(12.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                ) {
                    Text(
                        text = strings.goutSafetyNotice,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                Spacer(Modifier.height(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { showFlareDialog = true },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(strings.addFlare)
                    }
                    OutlinedButton(
                        onClick = { showUricAcidDialog = true },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(strings.addUricAcid)
                    }
                    OutlinedButton(
                        onClick = { showExportWarning = true },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = flares.isNotEmpty() || uricAcidReadings.isNotEmpty(),
                    ) {
                        Text(strings.exportGoutCsv)
                    }
                    exportMessage?.let { message ->
                        Text(message, style = MaterialTheme.typography.bodySmall)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        UricAcidUnit.entries.forEach { unit ->
                            FilterChip(
                                selected = uricAcidUnit == unit,
                                onClick = { uricAcidUnit = unit },
                                label = { Text(unit.symbol) },
                            )
                        }
                    }
                }
            }

            item {
                GoutTrendCard(
                    flares = flares,
                    uricAcidReadings = uricAcidReadings,
                    displayUnit = uricAcidUnit,
                    strings = strings,
                )
            }

            item {
                GoutCalendarCard(
                    flares = flares,
                    uricAcidReadings = uricAcidReadings,
                    language = language,
                    strings = strings,
                )
            }

            item {
                Text(
                    text = strings.flareHistory,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
            }
            if (flares.isEmpty()) {
                item { EmptyJournalCard(strings.noFlares, strings.noFlaresBody) }
            } else {
                items(flares) { entry ->
                    GoutFlareCard(
                        entry = entry,
                        strings = strings,
                        language = language,
                        onEdit = { flareToEdit = entry },
                        onDelete = { onDeleteFlare(entry) },
                    )
                }
            }

            item {
                Text(
                    text = strings.uricAcidHistory,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
            }
            if (uricAcidReadings.isEmpty()) {
                item {
                    EmptyJournalCard(
                        strings.noUricAcidReadings,
                        strings.noUricAcidReadingsBody,
                    )
                }
            } else {
                items(uricAcidReadings) { entry ->
                    UricAcidCard(
                        entry = entry,
                        displayUnit = uricAcidUnit,
                        strings = strings,
                        language = language,
                        onEdit = { uricAcidToEdit = entry },
                        onDelete = { onDeleteUricAcid(entry) },
                    )
                }
            }
        }
    }

    if (showFlareDialog || flareToEdit != null) {
        val initial = flareToEdit
        GoutFlareDialog(
            strings = strings,
            initialEntry = initial,
            onDismiss = {
                showFlareDialog = false
                flareToEdit = null
            },
            onSave = { joint, severity, hasSwelling, notes ->
                val entry = initial?.copy(
                    affectedJoint = joint,
                    painSeverity = severity,
                    hasSwelling = hasSwelling,
                    notes = notes,
                ) ?: GoutFlareEntry(
                    startedAt = System.currentTimeMillis(),
                    affectedJoint = joint,
                    painSeverity = severity,
                    hasSwelling = hasSwelling,
                    notes = notes,
                )
                if (initial == null) onAddFlare(entry) else onUpdateFlare(entry)
                showFlareDialog = false
                flareToEdit = null
            },
        )
    }

    if (showUricAcidDialog || uricAcidToEdit != null) {
        val initial = uricAcidToEdit
        UricAcidDialog(
            strings = strings,
            initialEntry = initial,
            initialUnit = uricAcidUnit,
            onDismiss = {
                showUricAcidDialog = false
                uricAcidToEdit = null
            },
            onSave = { inputValue, unit, notes ->
                val valueMgDl = UricAcidConverter.toMgDl(inputValue, unit)
                val entry = initial?.copy(
                    valueMgDl = valueMgDl,
                    notes = notes,
                ) ?: UricAcidEntry(
                    measuredAt = System.currentTimeMillis(),
                    valueMgDl = valueMgDl,
                    notes = notes,
                )
                if (initial == null) onAddUricAcid(entry) else onUpdateUricAcid(entry)
                uricAcidUnit = unit
                showUricAcidDialog = false
                uricAcidToEdit = null
            },
        )
    }

    if (showExportWarning) {
        AlertDialog(
            onDismissRequest = { showExportWarning = false },
            title = { Text(strings.goutExportWarningTitle) },
            text = { Text(strings.goutExportWarningBody) },
            confirmButton = {
                Button(
                    onClick = {
                        showExportWarning = false
                        exportLauncher.launch("sehti-gout-${LocalDate.now()}.csv")
                    },
                ) { Text(strings.exportContinue) }
            },
            dismissButton = {
                TextButton(onClick = { showExportWarning = false }) { Text(strings.cancel) }
            },
        )
    }
}

@Composable
private fun GoutTrendCard(
    flares: List<GoutFlareEntry>,
    uricAcidReadings: List<UricAcidEntry>,
    displayUnit: UricAcidUnit,
    strings: AppStrings,
) {
    var period by remember { mutableStateOf(GoutChartPeriod.WEEK) }
    val summary = remember(flares, uricAcidReadings, period) {
        GoutAnalytics.summarize(flares, uricAcidReadings, period)
    }
    val chartColor = MaterialTheme.colorScheme.primary
    val chartGuideColor = MaterialTheme.colorScheme.outlineVariant

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = strings.goutTrends,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                GoutChartPeriod.entries.forEach { candidate ->
                    FilterChip(
                        selected = period == candidate,
                        onClick = { period = candidate },
                        label = { Text(goutPeriodLabel(candidate, strings)) },
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                GoutMetric(
                    label = strings.flareCount,
                    value = summary.flareCount.toString(),
                    modifier = Modifier.weight(1f),
                )
                GoutMetric(
                    label = strings.averagePain,
                    value = formatOneDecimal(summary.averagePainSeverity),
                    modifier = Modifier.weight(1f),
                )
            }

            if (summary.uricAcidReadings.isEmpty()) {
                Text(
                    text = strings.noTrendData,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                val values = summary.uricAcidReadings.map { it.valueMgDl }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .semantics { contentDescription = strings.goutTrends },
                ) {
                    drawLine(
                        color = chartGuideColor,
                        start = Offset(0f, size.height / 2f),
                        end = Offset(size.width, size.height / 2f),
                    )
                    val minimum = values.minOrNull() ?: return@Canvas
                    val maximum = values.maxOrNull() ?: return@Canvas
                    val range = (maximum - minimum).takeIf { it > 0.0 } ?: 1.0
                    fun point(index: Int, value: Double): Offset {
                        val x = if (values.size == 1) {
                            size.width / 2f
                        } else {
                            index.toFloat() / (values.lastIndex).toFloat() * size.width
                        }
                        val normalized = ((value - minimum) / range).toFloat()
                        val y = size.height * 0.9f - normalized * size.height * 0.8f
                        return Offset(x, y)
                    }
                    val path = Path()
                    values.forEachIndexed { index, value ->
                        val position = point(index, value)
                        if (index == 0) path.moveTo(position.x, position.y)
                        else path.lineTo(position.x, position.y)
                        drawCircle(chartColor, radius = 5.dp.toPx(), center = position)
                    }
                    if (values.size > 1) {
                        drawPath(
                            path = path,
                            color = chartColor,
                            style = Stroke(width = 3.dp.toPx()),
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    GoutMetric(
                        label = strings.minimum,
                        value = formatUricAcidMetric(summary.minimumUricAcidMgDl, displayUnit),
                        modifier = Modifier.weight(1f),
                    )
                    GoutMetric(
                        label = strings.average,
                        value = formatUricAcidMetric(summary.averageUricAcidMgDl, displayUnit),
                        modifier = Modifier.weight(1f),
                    )
                    GoutMetric(
                        label = strings.maximum,
                        value = formatUricAcidMetric(summary.maximumUricAcidMgDl, displayUnit),
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun GoutMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        Column(Modifier.padding(10.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun GoutCalendarCard(
    flares: List<GoutFlareEntry>,
    uricAcidReadings: List<UricAcidEntry>,
    language: AppLanguage,
    strings: AppStrings,
) {
    val days = remember(flares, uricAcidReadings) {
        GoutAnalytics.recentCalendar(flares, uricAcidReadings)
    }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                text = strings.recentCalendar,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            days.chunked(7).forEach { week ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    week.forEach { day ->
                        GoutCalendarDayCell(
                            day = day,
                            language = language,
                            strings = strings,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
            Text(
                text = strings.calendarLegend,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun GoutCalendarDayCell(
    day: GoutCalendarDay,
    language: AppLanguage,
    strings: AppStrings,
    modifier: Modifier = Modifier,
) {
    val hasEvents = day.flareCount > 0 || day.uricAcidReadingCount > 0
    val description = buildString {
        append(formatCalendarDate(day.date, language))
        append(". ${strings.flareCount}: ${day.flareCount}")
        append(". ${strings.uricAcidHistory}: ${day.uricAcidReadingCount}")
    }
    Card(
        modifier = modifier.semantics { contentDescription = description },
        colors = CardDefaults.cardColors(
            containerColor = if (hasEvents) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            },
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(day.date.dayOfMonth.toString(), style = MaterialTheme.typography.labelMedium)
            val markers = buildList {
                if (day.flareCount > 0) add("${strings.flareMarker}${day.flareCount}")
                if (day.uricAcidReadingCount > 0) {
                    add("${strings.uricAcidMarker}${day.uricAcidReadingCount}")
                }
            }
            Text(
                text = markers.joinToString(" ").ifEmpty { "·" },
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (hasEvents) FontWeight.Bold else FontWeight.Normal,
            )
        }
    }
}

@Composable
private fun EmptyJournalCard(title: String, body: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun GoutFlareCard(
    entry: GoutFlareEntry,
    strings: AppStrings,
    language: AppLanguage,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = entry.affectedJoint,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                )
                Row {
                    TextButton(onClick = onEdit) { Text(strings.edit) }
                    TextButton(onClick = onDelete) { Text(strings.delete) }
                }
            }
            Text("${strings.painSeverity}: ${entry.painSeverity}")
            if (entry.hasSwelling) {
                Text(strings.swellingPresent, fontWeight = FontWeight.SemiBold)
            }
            Text(
                text = formatJournalTime(entry.startedAt, language),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (entry.notes.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(entry.notes)
            }
        }
    }
}

@Composable
private fun UricAcidCard(
    entry: UricAcidEntry,
    displayUnit: UricAcidUnit,
    strings: AppStrings,
    language: AppLanguage,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "${UricAcidConverter.formatted(entry.valueMgDl, displayUnit)} " +
                        displayUnit.symbol,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                )
                Row {
                    TextButton(onClick = onEdit) { Text(strings.edit) }
                    TextButton(onClick = onDelete) { Text(strings.delete) }
                }
            }
            Text(
                text = formatJournalTime(entry.measuredAt, language),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (entry.notes.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(entry.notes)
            }
        }
    }
}

@Composable
private fun GoutFlareDialog(
    strings: AppStrings,
    initialEntry: GoutFlareEntry?,
    onDismiss: () -> Unit,
    onSave: (String, Int, Boolean, String) -> Unit,
) {
    var joint by remember(initialEntry) { mutableStateOf(initialEntry?.affectedJoint.orEmpty()) }
    var pain by remember(initialEntry) { mutableStateOf(initialEntry?.painSeverity?.toString().orEmpty()) }
    var hasSwelling by remember(initialEntry) { mutableStateOf(initialEntry?.hasSwelling ?: false) }
    var notes by remember(initialEntry) { mutableStateOf(initialEntry?.notes.orEmpty()) }
    var jointError by remember { mutableStateOf(false) }
    var painError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialEntry == null) strings.addFlare else strings.editFlare) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = joint,
                    onValueChange = { joint = it.take(100); jointError = false },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(strings.affectedJoint) },
                    isError = jointError,
                    supportingText = if (jointError) ({ Text(strings.invalidJoint) }) else null,
                    singleLine = true,
                )
                OutlinedTextField(
                    value = pain,
                    onValueChange = { pain = it.take(2); painError = false },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(strings.painSeverity) },
                    isError = painError,
                    supportingText = if (painError) ({ Text(strings.invalidPainSeverity) }) else null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                )
                FilterChip(
                    selected = hasSwelling,
                    onClick = { hasSwelling = !hasSwelling },
                    label = { Text(strings.swellingPresent) },
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it.take(500) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("${strings.notes} (${strings.optional})") },
                    minLines = 2,
                    maxLines = 4,
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val severity = pain.toIntOrNull()
                    jointError = joint.isBlank()
                    painError = severity == null || severity !in GoutFlareEntry.PAIN_RANGE
                    if (!jointError && !painError && severity != null) {
                        onSave(joint.trim(), severity, hasSwelling, notes)
                    }
                },
            ) { Text(strings.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } },
    )
}

@Composable
private fun UricAcidDialog(
    strings: AppStrings,
    initialEntry: UricAcidEntry?,
    initialUnit: UricAcidUnit,
    onDismiss: () -> Unit,
    onSave: (Double, UricAcidUnit, String) -> Unit,
) {
    var unit by remember(initialEntry, initialUnit) { mutableStateOf(initialUnit) }
    var value by remember(initialEntry, initialUnit) {
        mutableStateOf(
            initialEntry?.let { UricAcidConverter.formatted(it.valueMgDl, initialUnit) }.orEmpty(),
        )
    }
    var notes by remember(initialEntry) { mutableStateOf(initialEntry?.notes.orEmpty()) }
    var showError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialEntry == null) strings.addUricAcid else strings.editUricAcid) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = value,
                    onValueChange = { value = it; showError = false },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(strings.uricAcidValue) },
                    suffix = { Text(unit.symbol) },
                    isError = showError,
                    supportingText = if (showError) ({ Text(strings.invalidValue) }) else null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    UricAcidUnit.entries.forEach { candidate ->
                        FilterChip(
                            selected = unit == candidate,
                            onClick = {
                                val parsed = value.replace(',', '.').toDoubleOrNull()
                                value = if (parsed != null && UricAcidConverter.isValidInput(parsed)) {
                                    val normalized = UricAcidConverter.toMgDl(parsed, unit)
                                    UricAcidConverter.formatted(normalized, candidate)
                                } else {
                                    value
                                }
                                unit = candidate
                                showError = false
                            },
                            label = { Text(candidate.symbol) },
                        )
                    }
                }
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it.take(500) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("${strings.notes} (${strings.optional})") },
                    minLines = 2,
                    maxLines = 4,
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val parsed = value.replace(',', '.').toDoubleOrNull()
                    if (parsed == null || !UricAcidConverter.isValidInput(parsed)) {
                        showError = true
                    } else {
                        onSave(parsed, unit, notes)
                    }
                },
            ) { Text(strings.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } },
    )
}

private fun goutPeriodLabel(period: GoutChartPeriod, strings: AppStrings): String = when (period) {
    GoutChartPeriod.DAY -> strings.last24Hours
    GoutChartPeriod.WEEK -> strings.last7Days
    GoutChartPeriod.MONTH -> strings.last30Days
}

private fun formatOneDecimal(value: Double?): String = value?.let {
    BigDecimal.valueOf(it)
        .setScale(1, RoundingMode.HALF_UP)
        .stripTrailingZeros()
        .toPlainString()
} ?: "—"

private fun formatUricAcidMetric(valueMgDl: Double?, unit: UricAcidUnit): String =
    valueMgDl?.let { "${UricAcidConverter.formatted(it, unit)} ${unit.symbol}" } ?: "—"

private fun formatCalendarDate(date: LocalDate, language: AppLanguage): String =
    DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)
        .withLocale(localeFor(language))
        .format(date)

private fun formatJournalTime(timestamp: Long, language: AppLanguage): String {
    return DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT)
        .withLocale(localeFor(language))
        .withZone(ZoneId.systemDefault())
        .format(Instant.ofEpochMilli(timestamp))
}

private fun localeFor(language: AppLanguage): Locale = when (language) {
        AppLanguage.ARABIC -> Locale.forLanguageTag("ar")
        AppLanguage.DARIJA -> Locale.forLanguageTag("ary-MA")
        AppLanguage.FRENCH -> Locale.FRENCH
}
