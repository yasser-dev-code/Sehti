package com.yasserdev.sehti.ui.screens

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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ChecklistAnalytics
import com.yasserdev.sehti.domain.model.ChecklistCompletion
import com.yasserdev.sehti.domain.model.ChecklistTask
import com.yasserdev.sehti.localization.ChecklistStrings
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.checklistStringsFor
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@Composable
fun DailyChecklistScreen(
    language: AppLanguage,
    tasks: List<ChecklistTask>,
    completions: List<ChecklistCompletion>,
    onAddTask: (ChecklistTask) -> Unit,
    onUpdateTask: (ChecklistTask) -> Unit,
    onDeleteTask: (ChecklistTask) -> Unit,
    onSetCompleted: (ChecklistTask, LocalDate, Boolean) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = checklistStringsFor(language)
    val today = LocalDate.now()
    val completedToday = remember(completions, today) {
        ChecklistAnalytics.completedTaskIdsForDate(completions, today)
    }
    val history = remember(completions) { ChecklistAnalytics.history(completions) }
    val availableSuggestions = remember(tasks, strings) {
        strings.suggestionsList.filter { suggestion ->
            tasks.none { it.title.equals(suggestion, ignoreCase = true) }
        }
    }
    var taskToEdit by remember { mutableStateOf<ChecklistTask?>(null) }
    var showTaskDialog by remember { mutableStateOf(false) }
    var taskToDelete by remember { mutableStateOf<ChecklistTask?>(null) }

    if (showTaskDialog) {
        ChecklistTaskDialog(
            strings = strings,
            initial = taskToEdit,
            onDismiss = { showTaskDialog = false; taskToEdit = null },
            onSave = { task ->
                if (task.id == 0L) onAddTask(task) else onUpdateTask(task)
                showTaskDialog = false
                taskToEdit = null
            },
        )
    }
    taskToDelete?.let { task ->
        AlertDialog(
            onDismissRequest = { taskToDelete = null },
            title = { Text(strings.deleteTaskTitle) },
            text = { Text(strings.deleteTaskBody) },
            confirmButton = {
                Button(onClick = { onDeleteTask(task); taskToDelete = null }) {
                    Text(strings.delete)
                }
            },
            dismissButton = {
                TextButton(onClick = { taskToDelete = null }) { Text(strings.cancel) }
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
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    ),
                ) {
                    Text(
                        strings.safetyNotice,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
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
                        Text(strings.progressTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(formatChecklistDate(today, language))
                        if (tasks.isEmpty()) {
                            Text(strings.noTasks)
                        } else {
                            Text(
                                strings.progress(completedToday.size, tasks.size),
                                style = MaterialTheme.typography.headlineMedium,
                            )
                            LinearProgressIndicator(
                                progress = {
                                    (completedToday.size.toFloat() / tasks.size).coerceIn(0f, 1f)
                                },
                                modifier = Modifier.fillMaxWidth(),
                            )
                            Text(strings.progressEncouragement)
                        }
                    }
                }
            }
            item {
                ChecklistSectionTitle(strings.tasks)
                Button(onClick = { taskToEdit = null; showTaskDialog = true }) {
                    Text(strings.addTask)
                }
            }
            if (tasks.isEmpty()) {
                item { ChecklistEmptyCard(strings.noTasks) }
            } else {
                items(tasks, key = { "checklist-task-${it.id}" }) { task ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(
                            Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(
                                    checked = task.id in completedToday,
                                    onCheckedChange = { checked ->
                                        onSetCompleted(task, today, checked)
                                    },
                                )
                                Text(
                                    task.title,
                                    modifier = Modifier.weight(1f),
                                    style = MaterialTheme.typography.titleMedium,
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { taskToEdit = task; showTaskDialog = true }) {
                                    Text(strings.edit)
                                }
                                TextButton(onClick = { taskToDelete = task }) {
                                    Text(strings.delete)
                                }
                            }
                        }
                    }
                }
            }
            item {
                ChecklistSectionTitle(strings.suggestions)
                Text(strings.suggestionGuidance)
            }
            items(availableSuggestions, key = { "suggestion-$it" }) { suggestion ->
                Card(Modifier.fillMaxWidth()) {
                    Column(
                        Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(suggestion, style = MaterialTheme.typography.titleMedium)
                        OutlinedButton(
                            onClick = { onAddTask(ChecklistTask(title = suggestion)) },
                        ) { Text(strings.addSuggestion) }
                    }
                }
            }
            item { ChecklistSectionTitle(strings.history) }
            if (history.isEmpty()) {
                item { ChecklistEmptyCard(strings.noHistory) }
            } else {
                items(history, key = { "checklist-history-${it.date}" }) { day ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(
                            Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                formatChecklistDate(day.date, language),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(strings.completedCount(day.completions.size))
                            day.completions.forEach { completion ->
                                Text("✓ ${completion.taskTitle}")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChecklistTaskDialog(
    strings: ChecklistStrings,
    initial: ChecklistTask?,
    onDismiss: () -> Unit,
    onSave: (ChecklistTask) -> Unit,
) {
    var title by remember(initial) { mutableStateOf(initial?.title.orEmpty()) }
    var error by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) strings.addTask else strings.editTask) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it.take(160); error = false },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(strings.taskTitle) },
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                    ),
                    isError = error,
                    minLines = 1,
                    maxLines = 3,
                )
                if (error) Text(strings.invalidTitle, color = MaterialTheme.colorScheme.error)
            }
        },
        confirmButton = {
            Button(onClick = {
                error = title.isBlank()
                if (!error) {
                    onSave(
                        ChecklistTask(
                            id = initial?.id ?: 0,
                            title = title.trim(),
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
private fun ChecklistSectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
}

@Composable
private fun ChecklistEmptyCard(text: String) {
    Card(Modifier.fillMaxWidth()) { Text(text, modifier = Modifier.padding(16.dp)) }
}

private fun formatChecklistDate(date: LocalDate, language: AppLanguage): String =
    date.format(
        DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)
            .withLocale(checklistLocale(language)),
    )

private fun checklistLocale(language: AppLanguage): Locale = when (language) {
    AppLanguage.ARABIC -> Locale.forLanguageTag("ar")
    AppLanguage.DARIJA -> Locale.forLanguageTag("ary-MA")
    AppLanguage.FRENCH -> Locale.FRENCH
}
