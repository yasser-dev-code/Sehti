package com.yasserdev.sehti.ui.screens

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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.saveable.rememberSaveable
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.domain.model.UserSettings
import com.yasserdev.sehti.localization.LocalAppStrings
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    settings: UserSettings,
    onLanguageSelected: (AppLanguage) -> Unit,
    onThemeSelected: (ThemeMode) -> Unit,
    onFontScaleSelected: (Float) -> Unit,
    onDeleteAllHealthData: (() -> Unit) -> Unit,
    onBack: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showDeleteConfirmation by rememberSaveable { mutableStateOf(false) }

    if (showDeleteConfirmation) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirmation = false },
            title = { Text(strings.deleteAllConfirmTitle) },
            text = { Text(strings.deleteAllConfirmBody) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirmation = false
                        onDeleteAllHealthData {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar(strings.deleteAllComplete)
                            }
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error,
                    ),
                ) {
                    Text(strings.deleteAllConfirm)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirmation = false }) {
                    Text(strings.cancel)
                }
            },
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(strings.settings, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text(strings.back) }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SettingsGroup(title = strings.chooseLanguage) {
                ChipRow {
                    ChoiceChip("العربية", settings.language == AppLanguage.ARABIC) {
                        onLanguageSelected(AppLanguage.ARABIC)
                    }
                    ChoiceChip("الدارجة", settings.language == AppLanguage.DARIJA) {
                        onLanguageSelected(AppLanguage.DARIJA)
                    }
                    ChoiceChip("Français", settings.language == AppLanguage.FRENCH) {
                        onLanguageSelected(AppLanguage.FRENCH)
                    }
                }
            }
            SettingsGroup(title = strings.appearance) {
                ChipRow {
                    ChoiceChip(strings.light, settings.themeMode == ThemeMode.LIGHT) {
                        onThemeSelected(ThemeMode.LIGHT)
                    }
                    ChoiceChip(strings.dark, settings.themeMode == ThemeMode.DARK) {
                        onThemeSelected(ThemeMode.DARK)
                    }
                    ChoiceChip(strings.system, settings.themeMode == ThemeMode.SYSTEM) {
                        onThemeSelected(ThemeMode.SYSTEM)
                    }
                }
            }
            SettingsGroup(title = strings.textSize) {
                ChipRow {
                    ChoiceChip(strings.small, settings.fontScale == 0.9f) { onFontScaleSelected(0.9f) }
                    ChoiceChip(strings.normal, settings.fontScale == 1f) { onFontScaleSelected(1f) }
                    ChoiceChip(strings.large, settings.fontScale == 1.3f) { onFontScaleSelected(1.3f) }
                }
            }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp)) {
                    Text(
                        text = strings.medicalDisclaimer,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(strings.disclaimerBody, style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = strings.offlinePrivate,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
            SettingsGroup(title = strings.privacyControls) {
                Text(
                    text = strings.deleteAllHealthDataSummary,
                    style = MaterialTheme.typography.bodyLarge,
                )
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = { showDeleteConfirmation = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError,
                    ),
                ) {
                    Text(strings.deleteAllHealthData)
                }
            }
        }
    }
}

@Composable
private fun SettingsGroup(title: String, content: @Composable () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun ChipRow(content: @Composable () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        content()
    }
}

@Composable
private fun ChoiceChip(label: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
    )
}
