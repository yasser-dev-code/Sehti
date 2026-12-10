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
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.export.GlucoseCsvExporter
import com.yasserdev.sehti.domain.glucose.GlucoseAnalytics
import com.yasserdev.sehti.domain.glucose.GlucoseChartPeriod
import com.yasserdev.sehti.domain.model.GlucoseConverter
import com.yasserdev.sehti.domain.model.GlucoseTargetRange
import com.yasserdev.sehti.domain.model.GlucoseUnit
import com.yasserdev.sehti.domain.model.MeasurementContext
import com.yasserdev.sehti.localization.AppStrings
import com.yasserdev.sehti.localization.LocalAppStrings
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@Composable
fun GlucoseJournalScreen(
    entries: List<BloodGlucoseEntry>,
    language: AppLanguage,
    targetRange: GlucoseTargetRange?,
    onAdd: (BloodGlucoseEntry) -> Unit,
    onUpdate: (BloodGlucoseEntry) -> Unit,
    onDelete: (BloodGlucoseEntry) -> Unit,
    onTargetRangeChange: (GlucoseTargetRange?) -> Unit,
    onBack: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val context = LocalContext.current
    var showAddDialog by remember { mutableStateOf(false) }
    var entryToEdit by remember { mutableStateOf<BloodGlucoseEntry?>(null) }
    var showExportWarning by remember { mutableStateOf(false) }
    var showTargetDialog by remember { mutableStateOf(false) }
    var exportMessage by remember { mutableStateOf<String?>(null) }
    var displayUnit by remember { mutableStateOf(GlucoseUnit.MG_DL) }
    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv"),
    ) { uri ->
        if (uri != null) {
            exportMessage = runCatching {
                context.contentResolver.openOutputStream(uri)?.bufferedWriter(Charsets.UTF_8)?.use {
                    it.write(GlucoseCsvExporter.create(entries))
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
                title = { Text(strings.glucoseJournal, fontWeight = FontWeight.Bold) },
                navigationIcon = { TextButton(onClick = onBack) { Text(strings.back) } },
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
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
                Text(strings.glucoseJournalSubtitle, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = { showExportWarning = true },
                    enabled = entries.isNotEmpty(),
                ) {
                    Text(strings.exportCsv)
                }
                exportMessage?.let { message ->
                    Spacer(Modifier.height(8.dp))
                    Text(message, style = MaterialTheme.typography.bodySmall)
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GlucoseUnit.entries.forEach { unit ->
                        FilterChip(
                            selected = displayUnit == unit,
                            onClick = { displayUnit = unit },
                            label = { Text(unit.symbol) },
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                TargetRangeCard(
                    targetRange = targetRange,
                    displayUnit = displayUnit,
                    strings = strings,
                    onConfigure = { showTargetDialog = true },
                )
                Spacer(Modifier.height(12.dp))
                GlucoseTrendCard(
                    entries = entries,
                    targetRange = targetRange,
                    displayUnit = displayUnit,
                    strings = strings,
                )
                Spacer(Modifier.height(12.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                ) {
                    Text(
                        text = strings.glucoseSafetyNotice,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
            if (entries.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 48.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            strings.noMeasurements,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            strings.noMeasurementsBody,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            } else {
                items(entries, key = { it.id }) { entry ->
                    GlucoseEntryCard(
                        entry = entry,
                        displayUnit = displayUnit,
                        strings = strings,
                        language = language,
                        onEdit = { entryToEdit = entry },
                        onDelete = { onDelete(entry) },
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AddGlucoseDialog(
            strings = strings,
            initialEntry = null,
            onDismiss = { showAddDialog = false },
            onSave = { value, unit, context, notes ->
                onAdd(
                    BloodGlucoseEntry(
                        measuredAt = System.currentTimeMillis(),
                        valueMgDl = GlucoseConverter.toMgDl(value, unit),
                        context = context,
                        notes = notes.trim(),
                    ),
                )
                showAddDialog = false
            },
        )
    }

    entryToEdit?.let { entry ->
        AddGlucoseDialog(
            strings = strings,
            initialEntry = entry,
            onDismiss = { entryToEdit = null },
            onSave = { value, unit, measurementContext, notes ->
                onUpdate(
                    entry.copy(
                        valueMgDl = GlucoseConverter.toMgDl(value, unit),
                        context = measurementContext,
                        notes = notes.trim(),
                    ),
                )
                entryToEdit = null
            },
        )
    }

    if (showTargetDialog) {
        GlucoseTargetDialog(
            strings = strings,
            targetRange = targetRange,
            displayUnit = displayUnit,
            onDismiss = { showTargetDialog = false },
            onSave = { range ->
                onTargetRangeChange(range)
                showTargetDialog = false
            },
        )
    }

    if (showExportWarning) {
        AlertDialog(
            onDismissRequest = { showExportWarning = false },
            title = { Text(strings.exportWarningTitle) },
            text = { Text(strings.exportWarningBody) },
            confirmButton = {
                Button(
                    onClick = {
                        showExportWarning = false
                        exportLauncher.launch("sehti-glucose-${java.time.LocalDate.now()}.csv")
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
private fun TargetRangeCard(
    targetRange: GlucoseTargetRange?,
    displayUnit: GlucoseUnit,
    strings: AppStrings,
    onConfigure: () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = strings.targetRange,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = targetRange?.let { range ->
                    "${GlucoseConverter.formatted(range.lowerMgDl, displayUnit)}–" +
                        "${GlucoseConverter.formatted(range.upperMgDl, displayUnit)} ${displayUnit.symbol}"
                } ?: strings.targetNotSet,
                style = MaterialTheme.typography.bodyLarge,
            )
            Spacer(Modifier.height(10.dp))
            OutlinedButton(onClick = onConfigure) {
                Text(strings.configureTarget)
            }
        }
    }
}

@Composable
private fun GlucoseTrendCard(
    entries: List<BloodGlucoseEntry>,
    targetRange: GlucoseTargetRange?,
    displayUnit: GlucoseUnit,
    strings: AppStrings,
) {
    var period by rememberSaveable { mutableStateOf(GlucoseChartPeriod.WEEK) }
    val nowMillis = remember(entries) { System.currentTimeMillis() }
    val summary = remember(entries, period, nowMillis) {
        GlucoseAnalytics.summarize(entries, period, nowMillis)
    }
    val lineColor = MaterialTheme.colorScheme.primary
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val targetColor = MaterialTheme.colorScheme.tertiary

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = strings.glucoseTrends,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                GlucoseChartPeriod.entries.forEach { candidate ->
                    FilterChip(
                        selected = period == candidate,
                        onClick = { period = candidate },
                        label = { Text(chartPeriodLabel(candidate, strings)) },
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            if (summary.entries.isEmpty()) {
                Text(
                    text = strings.noTrendData,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                val chartDescription = listOf(
                    strings.glucoseTrends,
                    "${strings.minimum}: ${formatTrendValue(summary.minimumMgDl, displayUnit)}",
                    "${strings.average}: ${formatTrendValue(summary.averageMgDl, displayUnit)}",
                    "${strings.maximum}: ${formatTrendValue(summary.maximumMgDl, displayUnit)}",
                ).joinToString(". ")
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .semantics { contentDescription = chartDescription },
                ) {
                    val values = summary.entries.map { it.valueMgDl }
                    val bounds = buildList {
                        addAll(values)
                        targetRange?.let { range ->
                            add(range.lowerMgDl)
                            add(range.upperMgDl)
                        }
                    }
                    val rawMinimum = bounds.minOrNull() ?: 0.0
                    val rawMaximum = bounds.maxOrNull() ?: 1.0
                    val padding = ((rawMaximum - rawMinimum) * 0.1).coerceAtLeast(5.0)
                    val chartMinimum = (rawMinimum - padding).coerceAtLeast(0.0)
                    val chartMaximum = rawMaximum + padding
                    val startMillis = nowMillis - period.durationMillis
                    val timeSpan = period.durationMillis.toFloat()

                    fun x(measuredAt: Long): Float =
                        ((measuredAt - startMillis).toFloat() / timeSpan)
                            .coerceIn(0f, 1f) * size.width

                    fun y(valueMgDl: Double): Float =
                        size.height -
                            (((valueMgDl - chartMinimum) / (chartMaximum - chartMinimum)).toFloat() * size.height)

                    repeat(4) { index ->
                        val gridY = size.height * index / 3f
                        drawLine(gridColor, Offset(0f, gridY), Offset(size.width, gridY), strokeWidth = 1f)
                    }

                    targetRange?.let { range ->
                        val top = y(range.upperMgDl).coerceIn(0f, size.height)
                        val bottom = y(range.lowerMgDl).coerceIn(0f, size.height)
                        drawRect(
                            color = targetColor.copy(alpha = 0.16f),
                            topLeft = Offset(0f, top),
                            size = Size(size.width, (bottom - top).coerceAtLeast(0f)),
                        )
                    }

                    val path = Path()
                    summary.entries.forEachIndexed { index, entry ->
                        val point = Offset(x(entry.measuredAt), y(entry.valueMgDl))
                        if (index == 0) path.moveTo(point.x, point.y) else path.lineTo(point.x, point.y)
                    }
                    if (summary.entries.size > 1) {
                        drawPath(path, lineColor, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4f))
                    }
                    summary.entries.forEach { entry ->
                        drawCircle(lineColor, radius = 6f, center = Offset(x(entry.measuredAt), y(entry.valueMgDl)))
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    TrendMetric(strings.minimum, summary.minimumMgDl, displayUnit)
                    TrendMetric(strings.average, summary.averageMgDl, displayUnit)
                    TrendMetric(strings.maximum, summary.maximumMgDl, displayUnit)
                }
            }
        }
    }
}

@Composable
private fun TrendMetric(label: String, valueMgDl: Double?, displayUnit: GlucoseUnit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(
            text = formatTrendValue(valueMgDl, displayUnit),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
        )
    }
}

private fun formatTrendValue(valueMgDl: Double?, displayUnit: GlucoseUnit): String =
    valueMgDl?.let { "${GlucoseConverter.formatted(it, displayUnit)} ${displayUnit.symbol}" } ?: "—"

@Composable
private fun GlucoseTargetDialog(
    strings: AppStrings,
    targetRange: GlucoseTargetRange?,
    displayUnit: GlucoseUnit,
    onDismiss: () -> Unit,
    onSave: (GlucoseTargetRange?) -> Unit,
) {
    var lowerText by remember(targetRange, displayUnit) {
        mutableStateOf(targetRange?.let { GlucoseConverter.formatted(it.lowerMgDl, displayUnit) }.orEmpty())
    }
    var upperText by remember(targetRange, displayUnit) {
        mutableStateOf(targetRange?.let { GlucoseConverter.formatted(it.upperMgDl, displayUnit) }.orEmpty())
    }
    var showError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.targetRange) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(strings.targetSafetyNotice)
                OutlinedTextField(
                    value = lowerText,
                    onValueChange = { lowerText = it; showError = false },
                    label = { Text(strings.lowerTarget) },
                    suffix = { Text(displayUnit.symbol) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    isError = showError,
                )
                OutlinedTextField(
                    value = upperText,
                    onValueChange = { upperText = it; showError = false },
                    label = { Text(strings.upperTarget) },
                    suffix = { Text(displayUnit.symbol) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    isError = showError,
                    supportingText = if (showError) ({ Text(strings.invalidTargetRange) }) else null,
                )
                if (targetRange != null) {
                    TextButton(onClick = { onSave(null) }) {
                        Text(strings.removeTarget)
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val lower = parseDecimal(lowerText)?.let { GlucoseConverter.toMgDl(it, displayUnit) }
                    val upper = parseDecimal(upperText)?.let { GlucoseConverter.toMgDl(it, displayUnit) }
                    val range = GlucoseTargetRange.fromOrNull(lower, upper)
                    if (range == null) showError = true else onSave(range)
                },
            ) {
                Text(strings.save)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } },
    )
}

@Composable
private fun GlucoseEntryCard(
    entry: BloodGlucoseEntry,
    displayUnit: GlucoseUnit,
    strings: AppStrings,
    language: AppLanguage,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    val locale = when (language) {
        AppLanguage.ARABIC -> Locale.forLanguageTag("ar")
        AppLanguage.DARIJA -> Locale.forLanguageTag("ary-MA")
        AppLanguage.FRENCH -> Locale.FRENCH
    }
    val formatter = remember(locale) {
        DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT)
            .withLocale(locale)
            .withZone(ZoneId.systemDefault())
    }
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
                    text = "${GlucoseConverter.formatted(entry.valueMgDl, displayUnit)} ${displayUnit.symbol}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                )
                Row {
                    TextButton(onClick = onEdit) { Text(strings.edit) }
                    TextButton(onClick = onDelete) { Text(strings.delete) }
                }
            }
            Text(contextLabel(entry.context, strings), style = MaterialTheme.typography.titleMedium)
            Text(
                formatter.format(Instant.ofEpochMilli(entry.measuredAt)),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (entry.notes.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(entry.notes, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun AddGlucoseDialog(
    strings: AppStrings,
    initialEntry: BloodGlucoseEntry?,
    onDismiss: () -> Unit,
    onSave: (Double, GlucoseUnit, MeasurementContext, String) -> Unit,
) {
    var valueText by remember(initialEntry) {
        mutableStateOf(
            initialEntry?.let { GlucoseConverter.formatted(it.valueMgDl, GlucoseUnit.MG_DL) }.orEmpty(),
        )
    }
    var unit by remember { mutableStateOf(GlucoseUnit.MG_DL) }
    var context by remember(initialEntry) {
        mutableStateOf(initialEntry?.context ?: MeasurementContext.FASTING)
    }
    var notes by remember(initialEntry) { mutableStateOf(initialEntry?.notes.orEmpty()) }
    var showError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialEntry == null) strings.addMeasurement else strings.editMeasurement) },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(
                    value = valueText,
                    onValueChange = { valueText = it; showError = false },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(strings.valueLabel) },
                    suffix = { Text(unit.symbol) },
                    isError = showError,
                    supportingText = if (showError) ({ Text(strings.invalidValue) }) else null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    GlucoseUnit.entries.forEach { candidate ->
                        FilterChip(
                            selected = unit == candidate,
                            onClick = { unit = candidate },
                            label = { Text(candidate.symbol) },
                        )
                    }
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    MeasurementContext.entries.forEach { candidate ->
                        FilterChip(
                            selected = context == candidate,
                            onClick = { context = candidate },
                            label = { Text(contextLabel(candidate, strings)) },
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
                    val parsed = parseDecimal(valueText)
                    if (parsed == null || !GlucoseConverter.isValidInput(parsed)) {
                        showError = true
                    } else {
                        onSave(parsed, unit, context, notes)
                    }
                },
            ) { Text(strings.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } },
    )
}

private fun parseDecimal(value: String): Double? = value.replace(',', '.').toDoubleOrNull()

private fun chartPeriodLabel(period: GlucoseChartPeriod, strings: AppStrings): String = when (period) {
    GlucoseChartPeriod.DAY -> strings.last24Hours
    GlucoseChartPeriod.WEEK -> strings.last7Days
    GlucoseChartPeriod.MONTH -> strings.last30Days
}

private fun contextLabel(context: MeasurementContext, strings: AppStrings): String = when (context) {
    MeasurementContext.FASTING -> strings.fasting
    MeasurementContext.BEFORE_MEAL -> strings.beforeMeal
    MeasurementContext.AFTER_MEAL -> strings.afterMeal
    MeasurementContext.BEDTIME -> strings.bedtime
    MeasurementContext.OTHER -> strings.other
}
