package com.yasserdev.sehti.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.yasserdev.sehti.SehtiApplication
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.model.GlucoseTargetRange
import com.yasserdev.sehti.domain.model.GoutFlareEntry
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.domain.model.UricAcidEntry
import com.yasserdev.sehti.domain.model.UserSettings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AppUiState(
    val isLoading: Boolean = true,
    val settings: UserSettings = UserSettings(),
)

class SehtiViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as SehtiApplication).preferencesRepository
    private val healthRepository = (application as SehtiApplication).healthRepository

    val uiState: StateFlow<AppUiState> = repository.settings
        .map { AppUiState(isLoading = false, settings = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = AppUiState(),
        )

    val bloodGlucoseEntries: StateFlow<List<BloodGlucoseEntry>> =
        healthRepository.bloodGlucoseEntries.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val goutFlares: StateFlow<List<GoutFlareEntry>> =
        healthRepository.goutFlares.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val uricAcidReadings: StateFlow<List<UricAcidEntry>> =
        healthRepository.uricAcidReadings.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    fun setLanguage(language: AppLanguage) = viewModelScope.launch {
        repository.setLanguage(language)
    }

    fun setThemeMode(themeMode: ThemeMode) = viewModelScope.launch {
        repository.setThemeMode(themeMode)
    }

    fun setFontScale(fontScale: Float) = viewModelScope.launch {
        repository.setFontScale(fontScale)
    }

    fun acceptDisclaimer() = viewModelScope.launch {
        repository.acceptDisclaimer()
    }

    fun addBloodGlucoseEntry(entry: BloodGlucoseEntry) = viewModelScope.launch {
        healthRepository.addBloodGlucoseEntry(entry)
    }

    fun deleteBloodGlucoseEntry(entry: BloodGlucoseEntry) = viewModelScope.launch {
        healthRepository.deleteBloodGlucoseEntry(entry)
    }

    fun updateBloodGlucoseEntry(entry: BloodGlucoseEntry) = viewModelScope.launch {
        healthRepository.updateBloodGlucoseEntry(entry)
    }

    fun addGoutFlare(entry: GoutFlareEntry) = viewModelScope.launch {
        healthRepository.addGoutFlare(entry)
    }

    fun updateGoutFlare(entry: GoutFlareEntry) = viewModelScope.launch {
        healthRepository.updateGoutFlare(entry)
    }

    fun deleteGoutFlare(entry: GoutFlareEntry) = viewModelScope.launch {
        healthRepository.deleteGoutFlare(entry)
    }

    fun addUricAcidEntry(entry: UricAcidEntry) = viewModelScope.launch {
        healthRepository.addUricAcidEntry(entry)
    }

    fun updateUricAcidEntry(entry: UricAcidEntry) = viewModelScope.launch {
        healthRepository.updateUricAcidEntry(entry)
    }

    fun deleteUricAcidEntry(entry: UricAcidEntry) = viewModelScope.launch {
        healthRepository.deleteUricAcidEntry(entry)
    }

    fun deleteAllHealthData(onComplete: () -> Unit = {}) = viewModelScope.launch {
        healthRepository.deleteAllHealthData()
        repository.clearHealthPreferences()
        onComplete()
    }

    fun setGlucoseTargetRange(targetRange: GlucoseTargetRange?) = viewModelScope.launch {
        repository.setGlucoseTargetRange(targetRange)
    }
}
