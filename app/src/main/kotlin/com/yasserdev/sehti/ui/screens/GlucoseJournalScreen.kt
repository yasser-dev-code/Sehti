package com.yasserdev.sehti.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.export.GlucoseCsvExporter
import com.yasserdev.sehti.domain.model.GlucoseConverter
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
    onAdd: (BloodGlucoseEntry) -> Unit,
    onUpdate: (BloodGlucoseEntry) -> Unit,
    onDelete: (BloodGlucoseEntry) -> Unit,
    onBack: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val context = LocalContext.current
    var showAddDialog by remember { mutableStateOf(false) }
    var entryToEdit by remember { mutableStateOf<BloodGlucoseEntry?>(null) }
    var showExportWarning by remember { mutableStateOf(false) }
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
                    val parsed = valueText.replace(',', '.').toDoubleOrNull()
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

private fun contextLabel(context: MeasurementContext, strings: AppStrings): String = when (context) {
    MeasurementContext.FASTING -> strings.fasting
    MeasurementContext.BEFORE_MEAL -> strings.beforeMeal
    MeasurementContext.AFTER_MEAL -> strings.afterMeal
    MeasurementContext.BEDTIME -> strings.bedtime
    MeasurementContext.OTHER -> strings.other
}
