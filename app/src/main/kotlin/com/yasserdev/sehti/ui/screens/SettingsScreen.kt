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
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.domain.model.UserSettings
import com.yasserdev.sehti.localization.LocalAppStrings

@Composable
fun SettingsScreen(
    settings: UserSettings,
    onLanguageSelected: (AppLanguage) -> Unit,
    onThemeSelected: (ThemeMode) -> Unit,
    onFontScaleSelected: (Float) -> Unit,
    onBack: () -> Unit,
) {
    val strings = LocalAppStrings.current
    Scaffold(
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
