package com.yasserdev.sehti.ui.screens

import android.Manifest
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.pm.PackageManager
import android.os.Build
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.MAX_WATER_AMOUNT_ML
import com.yasserdev.sehti.domain.model.WaterAnalytics
import com.yasserdev.sehti.domain.model.WaterGlassPreset
import com.yasserdev.sehti.domain.model.WaterIntakeEntry
import com.yasserdev.sehti.domain.model.WaterReminder
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.WaterStrings
import com.yasserdev.sehti.localization.waterStringsFor
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@Composable
fun WaterTrackerScreen(
    language: AppLanguage,
    intakes: List<WaterIntakeEntry>,
    glassPresets: List<WaterGlassPreset>,
    reminders: List<WaterReminder>,
    goalMl: Int?,
    onSetGoal: (Int?) -> Unit,
    onAddIntake: (WaterIntakeEntry) -> Unit,
    onUpdateIntake: (WaterIntakeEntry) -> Unit,
    onDeleteIntake: (WaterIntakeEntry) -> Unit,
    onAddGlass: (WaterGlassPreset) -> Unit,
    onUpdateGlass: (WaterGlassPreset) -> Unit,
    onDeleteGlass: (WaterGlassPreset) -> Unit,
    onAddReminder: (WaterReminder) -> Unit,
    onUpdateReminder: (WaterReminder) -> Unit,
    onDeleteReminder: (WaterReminder) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = waterStringsFor(language)
    val context = LocalContext.current
    val summaries = remember(intakes) { WaterAnalytics.dailySummaries(intakes) }
    val todayTotal = remember(intakes) {
        WaterAnalytics.totalForDate(intakes, LocalDate.now())
    }
    var intakeToEdit by remember { mutableStateOf<WaterIntakeEntry?>(null) }
    var showIntakeDialog by remember { mutableStateOf(false) }
    var glassToEdit by remember { mutableStateOf<WaterGlassPreset?>(null) }
    var showGlassDialog by remember { mutableStateOf(false) }
    var reminderToEdit by remember { mutableStateOf<WaterReminder?>(null) }
    var showReminderDialog by remember { mutableStateOf(false) }
    var showGoalDialog by remember { mutableStateOf(false) }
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

    if (showGoalDialog) {
        WaterGoalDialog(
            strings = strings,
            currentGoal = goalMl,
            onDismiss = { showGoalDialog = false },
            onSave = { onSetGoal(it); showGoalDialog = false },
        )
    }
    if (showIntakeDialog) {
        WaterIntakeDialog(
            strings = strings,
            initial = intakeToEdit,
            onDismiss = { showIntakeDialog = false; intakeToEdit = null },
            onSave = { entry ->
                if (entry.id == 0L) onAddIntake(entry) else onUpdateIntake(entry)
                showIntakeDialog = false
                intakeToEdit = null
            },
        )
    }
    if (showGlassDialog) {
        WaterGlassDialog(
            strings = strings,
            initial = glassToEdit,
            onDismiss = { showGlassDialog = false; glassToEdit = null },
            onSave = { preset ->
                if (preset.id == 0L) onAddGlass(preset) else onUpdateGlass(preset)
                showGlassDialog = false
                glassToEdit = null
            },
        )
    }
    if (showReminderDialog) {
        WaterReminderDialog(
            strings = strings,
            initial = reminderToEdit,
            onDismiss = { showReminderDialog = false; reminderToEdit = null },
            onSave = { reminder ->
                if (reminder.id == 0L) onAddReminder(reminder) else onUpdateReminder(reminder)
                showReminderDialog = false
                reminderToEdit = null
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
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text(strings.subtitle, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(10.dp))
                WaterNoticeCard(strings.safetyNotice)
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                ) {
                    Column(
                        Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(strings.today, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        if (goalMl == null) {
                            Text(strings.milliliters(todayTotal), style = MaterialTheme.typography.headlineMedium)
                            Text(strings.noGoal)
                            Button(onClick = { showGoalDialog = true }) { Text(strings.setGoal) }
                        } else {
                            Text(strings.progress(todayTotal, goalMl), style = MaterialTheme.typography.headlineSmall)
                            LinearProgressIndicator(
                                progress = { (todayTotal.toFloat() / goalMl).coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth(),
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { showGoalDialog = true }) { Text(strings.editGoal) }
                                TextButton(onClick = { onSetGoal(null) }) { Text(strings.removeGoal) }
                            }
                        }
                    }
                }
            }
            item {
                SectionTitle(strings.intakeSection)
                Button(onClick = { intakeToEdit = null; showIntakeDialog = true }) {
                    Text(strings.addIntake)
                }
            }
            item {
                SectionTitle(strings.savedGlasses)
                OutlinedButton(onClick = { glassToEdit = null; showGlassDialog = true }) {
                    Text(strings.addGlass)
                }
            }
            if (glassPresets.isEmpty()) {
                item { EmptyWaterCard(strings.noGlasses) }
            } else {
                items(glassPresets, key = { "glass-${it.id}" }) { preset ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(
                            Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(preset.label, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(strings.milliliters(preset.amountMl))
                            Button(
                                onClick = {
                                    onAddIntake(
                                        WaterIntakeEntry(
                                            amountMl = preset.amountMl,
                                            consumedAt = System.currentTimeMillis(),
                                        ),
                                    )
                                },
                            ) { Text(strings.useGlass) }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { glassToEdit = preset; showGlassDialog = true }) {
                                    Text(strings.edit)
                                }
                                TextButton(onClick = { onDeleteGlass(preset) }) { Text(strings.delete) }
                            }
                        }
                    }
                }
            }
            item {
                SectionTitle(strings.reminders)
                Text(strings.reminderGuidance, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                OutlinedButton(onClick = { reminderToEdit = null; showReminderDialog = true }) {
                    Text(strings.addReminder)
                }
            }
            if (!permissionGranted && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                item {
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(strings.notificationPermissionTitle, fontWeight = FontWeight.Bold)
                            Text(strings.notificationPermissionBody)
                            Button(
                                onClick = { permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) },
                            ) { Text(strings.enableNotifications) }
                        }
                    }
                }
            }
            if (reminders.isEmpty()) {
                item { EmptyWaterCard(strings.noReminders) }
            } else {
                items(reminders, key = { "water-reminder-${it.id}" }) { reminder ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(
                            Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(formatMinuteOfDay(reminder.minuteOfDay), style = MaterialTheme.typography.titleLarge)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(if (reminder.isActive) strings.disable else strings.enable)
                                Spacer(Modifier.weight(1f))
                                Switch(
                                    checked = reminder.isActive,
                                    onCheckedChange = { onUpdateReminder(reminder.copy(isActive = it)) },
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { reminderToEdit = reminder; showReminderDialog = true }) {
                                    Text(strings.edit)
                                }
                                TextButton(onClick = { onDeleteReminder(reminder) }) { Text(strings.delete) }
                            }
                        }
                    }
                }
            }
            item { SectionTitle(strings.history) }
            if (summaries.isEmpty()) {
                item { EmptyWaterCard(strings.noHistory) }
            } else {
                items(summaries, key = { "water-day-${it.date}" }) { summary ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(
                            Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Text(
                                formatDate(summary.date, language),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                            )
                            Text("${strings.dailyTotal}: ${strings.milliliters(summary.totalMl)}")
                            summary.entries.forEach { entry ->
                                Column(
                                    Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Text(
                                        "${strings.milliliters(entry.amountMl)} • ${formatTimestamp(entry.consumedAt, language)}",
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedButton(onClick = { intakeToEdit = entry; showIntakeDialog = true }) {
                                            Text(strings.edit)
                                        }
                                        TextButton(onClick = { onDeleteIntake(entry) }) { Text(strings.delete) }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WaterNoticeCard(text: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
    ) {
        Text(text, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
}

@Composable
private fun EmptyWaterCard(text: String) {
    Card(Modifier.fillMaxWidth()) {
        Text(text, modifier = Modifier.padding(16.dp))
    }
}

@Composable
private fun WaterGoalDialog(
    strings: WaterStrings,
    currentGoal: Int?,
    onDismiss: () -> Unit,
    onSave: (Int) -> Unit,
) {
    var amount by remember(currentGoal) { mutableStateOf(currentGoal?.toString().orEmpty()) }
    var error by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (currentGoal == null) strings.setGoal else strings.editGoal) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(strings.goalGuidance)
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it.filter(Char::isDigit).take(5); error = false },
                    label = { Text(strings.goalAmount) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = error,
                    singleLine = true,
                )
                if (error) Text(strings.invalidAmount, color = MaterialTheme.colorScheme.error)
            }
        },
        confirmButton = {
            Button(onClick = {
                val parsed = amount.toIntOrNull()
                error = parsed == null || parsed !in 1..MAX_WATER_AMOUNT_ML
                if (!error) onSave(parsed!!)
            }) { Text(strings.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } },
    )
}

@Composable
private fun WaterIntakeDialog(
    strings: WaterStrings,
    initial: WaterIntakeEntry?,
    onDismiss: () -> Unit,
    onSave: (WaterIntakeEntry) -> Unit,
) {
    val context = LocalContext.current
    val initialDateTime = remember(initial) {
        initial?.consumedAt?.let { Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()) }
            ?: ZonedDateTime.now()
    }
    var amount by remember(initial) { mutableStateOf(initial?.amountMl?.toString().orEmpty()) }
    var date by remember(initial) { mutableStateOf(initialDateTime.toLocalDate()) }
    var time by remember(initial) { mutableStateOf(initialDateTime.toLocalTime()) }
    var error by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) strings.addIntake else strings.editIntake) },
        text = {
            Column(
                Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it.filter(Char::isDigit).take(5); error = false },
                    label = { Text(strings.amountMl) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = error,
                    singleLine = true,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = {
                        DatePickerDialog(
                            context,
                            { _, year, month, day -> date = LocalDate.of(year, month + 1, day) },
                            date.year,
                            date.monthValue - 1,
                            date.dayOfMonth,
                        ).show()
                    }) { Text(date.toString()) }
                    OutlinedButton(onClick = {
                        TimePickerDialog(
                            context,
                            { _, hour, minute -> time = LocalTime.of(hour, minute) },
                            time.hour,
                            time.minute,
                            true,
                        ).show()
                    }) { Text(formatTime(time)) }
                }
                if (error) Text(strings.invalidAmount, color = MaterialTheme.colorScheme.error)
            }
        },
        confirmButton = {
            Button(onClick = {
                val parsed = amount.toIntOrNull()
                error = parsed == null || parsed !in 1..MAX_WATER_AMOUNT_ML
                if (!error) {
                    onSave(
                        WaterIntakeEntry(
                            id = initial?.id ?: 0,
                            amountMl = parsed!!,
                            consumedAt = date.atTime(time).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
                            createdAt = initial?.createdAt ?: System.currentTimeMillis(),
                        ),
                    )
                }
            }) { Text(strings.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } },
    )
}

@Composable
private fun WaterGlassDialog(
    strings: WaterStrings,
    initial: WaterGlassPreset?,
    onDismiss: () -> Unit,
    onSave: (WaterGlassPreset) -> Unit,
) {
    var label by remember(initial) { mutableStateOf(initial?.label.orEmpty()) }
    var amount by remember(initial) { mutableStateOf(initial?.amountMl?.toString().orEmpty()) }
    var nameError by remember { mutableStateOf(false) }
    var amountError by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) strings.addGlass else strings.editGlass) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = label,
                    onValueChange = { label = it.take(60); nameError = false },
                    label = { Text(strings.glassName) },
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    isError = nameError,
                    singleLine = true,
                )
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it.filter(Char::isDigit).take(5); amountError = false },
                    label = { Text(strings.amountMl) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = amountError,
                    singleLine = true,
                )
                if (nameError) Text(strings.invalidName, color = MaterialTheme.colorScheme.error)
                if (amountError) Text(strings.invalidAmount, color = MaterialTheme.colorScheme.error)
            }
        },
        confirmButton = {
            Button(onClick = {
                val parsed = amount.toIntOrNull()
                nameError = label.isBlank()
                amountError = parsed == null || parsed !in 1..MAX_WATER_AMOUNT_ML
                if (!nameError && !amountError) {
                    onSave(
                        WaterGlassPreset(
                            id = initial?.id ?: 0,
                            label = label.trim(),
                            amountMl = parsed!!,
                            createdAt = initial?.createdAt ?: System.currentTimeMillis(),
                        ),
                    )
                }
            }) { Text(strings.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } },
    )
}

@Composable
private fun WaterReminderDialog(
    strings: WaterStrings,
    initial: WaterReminder?,
    onDismiss: () -> Unit,
    onSave: (WaterReminder) -> Unit,
) {
    val context = LocalContext.current
    var minuteOfDay by remember(initial) { mutableIntStateOf(initial?.minuteOfDay ?: 10 * 60) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) strings.addReminder else strings.editReminder) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(strings.reminderGuidance)
                OutlinedButton(onClick = {
                    TimePickerDialog(
                        context,
                        { _, hour, minute -> minuteOfDay = hour * 60 + minute },
                        minuteOfDay / 60,
                        minuteOfDay % 60,
                        true,
                    ).show()
                }) { Text("${strings.reminderTime}: ${formatMinuteOfDay(minuteOfDay)}") }
            }
        },
        confirmButton = {
            Button(onClick = {
                onSave(
                    WaterReminder(
                        id = initial?.id ?: 0,
                        minuteOfDay = minuteOfDay,
                        isActive = initial?.isActive ?: true,
                        createdAt = initial?.createdAt ?: System.currentTimeMillis(),
                    ),
                )
            }) { Text(strings.save) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } },
    )
}

private fun formatMinuteOfDay(minuteOfDay: Int): String =
    "%02d:%02d".format(Locale.ROOT, minuteOfDay / 60, minuteOfDay % 60)

private fun formatTime(time: LocalTime): String =
    "%02d:%02d".format(Locale.ROOT, time.hour, time.minute)

private fun formatDate(date: LocalDate, language: AppLanguage): String =
    date.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(localeForWater(language)))

private fun formatTimestamp(timestamp: Long, language: AppLanguage): String =
    Instant.ofEpochMilli(timestamp).atZone(ZoneId.systemDefault())
        .format(
            DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT)
                .withLocale(localeForWater(language)),
        )

private fun localeForWater(language: AppLanguage): Locale = when (language) {
    AppLanguage.ARABIC -> Locale.forLanguageTag("ar")
    AppLanguage.DARIJA -> Locale.forLanguageTag("ary-MA")
    AppLanguage.FRENCH -> Locale.FRENCH
}
