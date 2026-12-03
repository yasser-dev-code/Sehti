package com.yasserdev.sehti.ui.screens

import android.Manifest
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.CareEventReminder
import com.yasserdev.sehti.domain.model.CareEventType
import com.yasserdev.sehti.domain.model.MedicationIntake
import com.yasserdev.sehti.domain.model.MedicationReminder
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.ReminderStrings
import com.yasserdev.sehti.localization.reminderStringsFor
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@Composable
fun RemindersScreen(
    language: AppLanguage,
    medicationReminders: List<MedicationReminder>,
    medicationHistory: List<MedicationIntake>,
    careEvents: List<CareEventReminder>,
    onAddMedication: (MedicationReminder) -> Unit,
    onUpdateMedication: (MedicationReminder) -> Unit,
    onDeleteMedication: (MedicationReminder) -> Unit,
    onMarkMedicationTaken: (Long) -> Unit,
    onAddCareEvent: (CareEventReminder) -> Unit,
    onUpdateCareEvent: (CareEventReminder) -> Unit,
    onDeleteCareEvent: (CareEventReminder) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = reminderStringsFor(language)
    val context = LocalContext.current
    var permissionGranted by remember {
        mutableStateOf(
            Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS,
                ) == PackageManager.PERMISSION_GRANTED,
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { permissionGranted = it }
    var medicationToEdit by remember { mutableStateOf<MedicationReminder?>(null) }
    var showMedicationDialog by remember { mutableStateOf(false) }
    var careTypeToAdd by remember { mutableStateOf<CareEventType?>(null) }
    var careEventToEdit by remember { mutableStateOf<CareEventReminder?>(null) }

    if (showMedicationDialog) {
        MedicationReminderDialog(
            strings = strings,
            initial = medicationToEdit,
            onDismiss = {
                showMedicationDialog = false
                medicationToEdit = null
            },
            onSave = { reminder ->
                if (reminder.id == 0L) onAddMedication(reminder)
                else onUpdateMedication(reminder)
                showMedicationDialog = false
                medicationToEdit = null
            },
        )
    }

    val careDialogType = careEventToEdit?.eventType ?: careTypeToAdd
    if (careDialogType != null) {
        CareEventDialog(
            strings = strings,
            type = careDialogType,
            initial = careEventToEdit,
            onDismiss = {
                careTypeToAdd = null
                careEventToEdit = null
            },
            onSave = { event ->
                if (event.id == 0L) onAddCareEvent(event) else onUpdateCareEvent(event)
                careTypeToAdd = null
                careEventToEdit = null
            },
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.title, fontWeight = FontWeight.Bold) },
                navigationIcon = { TextButton(onClick = onBack) { Text(appStrings.back) } },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text(strings.subtitle, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(10.dp))
                NoticeCard(strings.safetyNotice, MaterialTheme.colorScheme.primaryContainer)
                Spacer(Modifier.height(10.dp))
                NoticeCard(strings.schedulingLimit, MaterialTheme.colorScheme.tertiaryContainer)
            }
            if (!permissionGranted && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                strings.notificationPermissionTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(strings.notificationPermissionBody)
                            Spacer(Modifier.height(10.dp))
                            Button(
                                onClick = {
                                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                },
                            ) { Text(strings.enableNotifications) }
                        }
                    }
                }
            }
            item {
                SectionHeader(
                    title = strings.medicationSection,
                    onAdd = {
                        showMedicationDialog = true
                        medicationToEdit = null
                    },
                    buttonLabel = { strings.addMedication },
                )
            }
            if (medicationReminders.isEmpty()) {
                item { EmptyCard(strings.noMedicationReminders) }
            } else {
                items(medicationReminders, key = { "med-${it.id}" }) { reminder ->
                    MedicationReminderCard(
                        reminder = reminder,
                        strings = strings,
                        appStrings = appStrings,
                        onToggle = { onUpdateMedication(reminder.copy(isActive = it)) },
                        onEdit = {
                            medicationToEdit = reminder
                            showMedicationDialog = true
                        },
                        onDelete = { onDeleteMedication(reminder) },
                        onTaken = { onMarkMedicationTaken(reminder.id) },
                    )
                }
            }
            item {
                Text(
                    strings.careEvents,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    OutlinedButton(onClick = { careTypeToAdd = CareEventType.APPOINTMENT }) {
                        Text(strings.addAppointment)
                    }
                    OutlinedButton(onClick = { careTypeToAdd = CareEventType.LAB_TEST }) {
                        Text(strings.addLabTest)
                    }
                }
            }
            if (careEvents.isEmpty()) {
                item { EmptyCard(strings.noCareEvents) }
            } else {
                items(careEvents, key = { "care-${it.id}" }) { event ->
                    CareEventCard(
                        event = event,
                        strings = strings,
                        language = language,
                        editLabel = appStrings.edit,
                        deleteLabel = appStrings.delete,
                        onToggle = { onUpdateCareEvent(event.copy(isActive = it)) },
                        onEdit = { careEventToEdit = event },
                        onDelete = { onDeleteCareEvent(event) },
                    )
                }
            }
            item {
                Text(
                    strings.medicationHistory,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
            }
            if (medicationHistory.isEmpty()) {
                item { EmptyCard(strings.noMedicationHistory) }
            } else {
                items(medicationHistory, key = { "history-${it.id}" }) { intake ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(14.dp)) {
                            Text(intake.medicationName, fontWeight = FontWeight.Bold)
                            Text(intake.prescribedDose)
                            Text(
                                "${strings.takenAt}: ${formatDateTime(intake.takenAt, language)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NoticeCard(text: String, color: androidx.compose.ui.graphics.Color) {
    Card(colors = CardDefaults.cardColors(containerColor = color)) {
        Text(text, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun SectionHeader(
    title: String,
    onAdd: () -> Unit,
    buttonLabel: () -> String,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        OutlinedButton(onClick = onAdd) { Text(buttonLabel()) }
    }
}

@Composable
private fun EmptyCard(text: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Text(
            text,
            modifier = Modifier.padding(18.dp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun MedicationReminderCard(
    reminder: MedicationReminder,
    strings: ReminderStrings,
    appStrings: com.yasserdev.sehti.localization.AppStrings,
    onToggle: (Boolean) -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onTaken: () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(reminder.medicationName, fontWeight = FontWeight.Bold)
                    Text(reminder.prescribedDose)
                }
                Switch(checked = reminder.isActive, onCheckedChange = onToggle)
            }
            Text("${formatMinuteOfDay(reminder.minuteOfDay)} • ${formatDays(reminder, strings)}")
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Button(onClick = onTaken) { Text(strings.markTaken) }
                TextButton(onClick = onEdit) { Text(appStrings.edit) }
                TextButton(onClick = onDelete) { Text(appStrings.delete) }
            }
        }
    }
}

@Composable
private fun CareEventCard(
    event: CareEventReminder,
    strings: ReminderStrings,
    language: AppLanguage,
    editLabel: String,
    deleteLabel: String,
    onToggle: (Boolean) -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        if (event.eventType == CareEventType.APPOINTMENT) {
                            strings.appointment
                        } else {
                            strings.labTest
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(event.title, style = MaterialTheme.typography.titleMedium)
                }
                Switch(checked = event.isActive, onCheckedChange = onToggle)
            }
            Text(formatDateTime(event.scheduledAt, language))
            if (event.notes.isNotBlank()) Text(event.notes)
            Row {
                TextButton(onClick = onEdit) { Text(editLabel) }
                TextButton(onClick = onDelete) { Text(deleteLabel) }
            }
        }
    }
}

@Composable
private fun MedicationReminderDialog(
    strings: ReminderStrings,
    initial: MedicationReminder?,
    onDismiss: () -> Unit,
    onSave: (MedicationReminder) -> Unit,
) {
    val context = LocalContext.current
    var name by remember(initial) { mutableStateOf(initial?.medicationName.orEmpty()) }
    var dose by remember(initial) { mutableStateOf(initial?.prescribedDose.orEmpty()) }
    var minuteOfDay by remember(initial) { mutableIntStateOf(initial?.minuteOfDay ?: 8 * 60) }
    var daysMask by remember(initial) {
        mutableIntStateOf(initial?.daysOfWeekMask ?: MedicationReminder.EVERY_DAY_MASK)
    }
    var fieldsError by remember { mutableStateOf(false) }
    var daysError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) strings.addMedication else strings.editMedication) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(100); fieldsError = false },
                    label = { Text(strings.medicationName) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                )
                OutlinedTextField(
                    value = dose,
                    onValueChange = { dose = it.take(100); fieldsError = false },
                    label = { Text(strings.prescribedDose) },
                    singleLine = true,
                )
                if (fieldsError) {
                    Text(strings.invalidRequiredFields, color = MaterialTheme.colorScheme.error)
                }
                OutlinedButton(
                    onClick = {
                        TimePickerDialog(
                            context,
                            { _, hour, minute -> minuteOfDay = hour * 60 + minute },
                            minuteOfDay / 60,
                            minuteOfDay % 60,
                            true,
                        ).show()
                    },
                ) { Text("${strings.reminderTime}: ${formatMinuteOfDay(minuteOfDay)}") }
                Text(strings.repeatsOn, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    strings.weekDaysShort.forEachIndexed { index, label ->
                        val bit = 1 shl index
                        FilterChip(
                            selected = daysMask and bit != 0,
                            onClick = {
                                daysMask = daysMask xor bit
                                daysError = false
                            },
                            label = { Text(label) },
                        )
                    }
                }
                if (daysError) {
                    Text(strings.chooseAtLeastOneDay, color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    fieldsError = name.isBlank() || dose.isBlank()
                    daysError = daysMask == 0
                    if (!fieldsError && !daysError) {
                        onSave(
                            MedicationReminder(
                                id = initial?.id ?: 0,
                                medicationName = name.trim(),
                                prescribedDose = dose.trim(),
                                minuteOfDay = minuteOfDay,
                                daysOfWeekMask = daysMask,
                                isActive = initial?.isActive ?: true,
                                createdAt = initial?.createdAt ?: System.currentTimeMillis(),
                            ),
                        )
                    }
                },
            ) { Text(LocalAppStrings.current.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(LocalAppStrings.current.cancel) } },
    )
}

@Composable
private fun CareEventDialog(
    strings: ReminderStrings,
    type: CareEventType,
    initial: CareEventReminder?,
    onDismiss: () -> Unit,
    onSave: (CareEventReminder) -> Unit,
) {
    val context = LocalContext.current
    val initialDateTime = remember(initial) {
        initial?.scheduledAt?.let {
            Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault())
        } ?: ZonedDateTime.now().plusDays(1).withSecond(0).withNano(0)
    }
    var title by remember(initial) { mutableStateOf(initial?.title.orEmpty()) }
    var notes by remember(initial) { mutableStateOf(initial?.notes.orEmpty()) }
    var date by remember(initial) { mutableStateOf(initialDateTime.toLocalDate()) }
    var time by remember(initial) { mutableStateOf(initialDateTime.toLocalTime()) }
    var titleError by remember { mutableStateOf(false) }
    var futureError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                if (initial != null) strings.editCareEvent
                else if (type == CareEventType.APPOINTMENT) strings.addAppointment
                else strings.addLabTest,
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it.take(100); titleError = false },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(strings.eventTitle) },
                    isError = titleError,
                    singleLine = true,
                )
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    OutlinedButton(
                        onClick = {
                            DatePickerDialog(
                                context,
                                { _, year, month, day -> date = LocalDate.of(year, month + 1, day) },
                                date.year,
                                date.monthValue - 1,
                                date.dayOfMonth,
                            ).show()
                        },
                    ) { Text("${strings.eventDate}: $date") }
                    OutlinedButton(
                        onClick = {
                            TimePickerDialog(
                                context,
                                { _, hour, minute -> time = LocalTime.of(hour, minute) },
                                time.hour,
                                time.minute,
                                true,
                            ).show()
                        },
                    ) { Text("${strings.eventTime}: ${formatTime(time)}") }
                }
                Text(strings.reminderAtEventTime, style = MaterialTheme.typography.bodySmall)
                if (futureError) {
                    Text(strings.futureDateRequired, color = MaterialTheme.colorScheme.error)
                }
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it.take(500) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(LocalAppStrings.current.notes) },
                    minLines = 2,
                    maxLines = 4,
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val scheduledAt = date.atTime(time).atZone(ZoneId.systemDefault())
                        .toInstant().toEpochMilli()
                    titleError = title.isBlank()
                    futureError = scheduledAt <= System.currentTimeMillis()
                    if (!titleError && !futureError) {
                        onSave(
                            CareEventReminder(
                                id = initial?.id ?: 0,
                                eventType = type,
                                title = title.trim(),
                                scheduledAt = scheduledAt,
                                notes = notes.trim(),
                                isActive = initial?.isActive ?: true,
                                createdAt = initial?.createdAt ?: System.currentTimeMillis(),
                            ),
                        )
                    }
                },
            ) { Text(LocalAppStrings.current.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(LocalAppStrings.current.cancel) } },
    )
}

private fun formatMinuteOfDay(minuteOfDay: Int): String =
    "%02d:%02d".format(Locale.ROOT, minuteOfDay / 60, minuteOfDay % 60)

private fun formatTime(time: LocalTime): String =
    "%02d:%02d".format(Locale.ROOT, time.hour, time.minute)

private fun formatDays(reminder: MedicationReminder, strings: ReminderStrings): String {
    if (reminder.daysOfWeekMask == MedicationReminder.EVERY_DAY_MASK) return strings.everyDay
    return strings.weekDaysShort.filterIndexed { index, _ ->
        reminder.daysOfWeekMask and (1 shl index) != 0
    }.joinToString("، ")
}

private fun formatDateTime(timestamp: Long, language: AppLanguage): String =
    DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT)
        .withLocale(
            when (language) {
                AppLanguage.ARABIC -> Locale.forLanguageTag("ar")
                AppLanguage.DARIJA -> Locale.forLanguageTag("ary-MA")
                AppLanguage.FRENCH -> Locale.FRENCH
            },
        )
        .withZone(ZoneId.systemDefault())
        .format(Instant.ofEpochMilli(timestamp))
