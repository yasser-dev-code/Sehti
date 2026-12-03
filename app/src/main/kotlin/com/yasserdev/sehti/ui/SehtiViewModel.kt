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
import com.yasserdev.sehti.domain.model.CareEventReminder
import com.yasserdev.sehti.domain.model.MedicationIntake
import com.yasserdev.sehti.domain.model.MedicationReminder
import com.yasserdev.sehti.domain.model.WaterGlassPreset
import com.yasserdev.sehti.domain.model.WaterIntakeEntry
import com.yasserdev.sehti.domain.model.WaterReminder
import com.yasserdev.sehti.domain.model.ChecklistCompletion
import com.yasserdev.sehti.domain.model.ChecklistTask
import java.time.LocalDate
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
    private val reminderRepository = (application as SehtiApplication).reminderRepository
    private val waterRepository = (application as SehtiApplication).waterRepository
    private val checklistRepository = (application as SehtiApplication).checklistRepository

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

    val medicationReminders: StateFlow<List<MedicationReminder>> =
        reminderRepository.medicationReminders.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val medicationHistory: StateFlow<List<MedicationIntake>> =
        reminderRepository.medicationHistory.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val careEvents: StateFlow<List<CareEventReminder>> =
        reminderRepository.careEvents.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val waterIntakes: StateFlow<List<WaterIntakeEntry>> =
        waterRepository.intakes.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val waterGlassPresets: StateFlow<List<WaterGlassPreset>> =
        waterRepository.glassPresets.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val waterReminders: StateFlow<List<WaterReminder>> =
        waterRepository.reminders.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val checklistTasks: StateFlow<List<ChecklistTask>> =
        checklistRepository.tasks.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val checklistCompletions: StateFlow<List<ChecklistCompletion>> =
        checklistRepository.completions.stateIn(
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

    fun addMedicationReminder(reminder: MedicationReminder) = viewModelScope.launch {
        reminderRepository.addMedicationReminder(reminder)
    }

    fun updateMedicationReminder(reminder: MedicationReminder) = viewModelScope.launch {
        reminderRepository.updateMedicationReminder(reminder)
    }

    fun deleteMedicationReminder(reminder: MedicationReminder) = viewModelScope.launch {
        reminderRepository.deleteMedicationReminder(reminder)
    }

    fun markMedicationTaken(reminderId: Long) = viewModelScope.launch {
        reminderRepository.markMedicationTaken(reminderId)
    }

    fun addCareEvent(event: CareEventReminder) = viewModelScope.launch {
        reminderRepository.addCareEvent(event)
    }

    fun updateCareEvent(event: CareEventReminder) = viewModelScope.launch {
        reminderRepository.updateCareEvent(event)
    }

    fun deleteCareEvent(event: CareEventReminder) = viewModelScope.launch {
        reminderRepository.deleteCareEvent(event)
    }

    fun addWaterIntake(entry: WaterIntakeEntry) = viewModelScope.launch {
        waterRepository.addIntake(entry)
    }

    fun updateWaterIntake(entry: WaterIntakeEntry) = viewModelScope.launch {
        waterRepository.updateIntake(entry)
    }

    fun deleteWaterIntake(entry: WaterIntakeEntry) = viewModelScope.launch {
        waterRepository.deleteIntake(entry)
    }

    fun addWaterGlass(preset: WaterGlassPreset) = viewModelScope.launch {
        waterRepository.addGlassPreset(preset)
    }

    fun updateWaterGlass(preset: WaterGlassPreset) = viewModelScope.launch {
        waterRepository.updateGlassPreset(preset)
    }

    fun deleteWaterGlass(preset: WaterGlassPreset) = viewModelScope.launch {
        waterRepository.deleteGlassPreset(preset)
    }

    fun addWaterReminder(reminder: WaterReminder) = viewModelScope.launch {
        waterRepository.addReminder(reminder)
    }

    fun updateWaterReminder(reminder: WaterReminder) = viewModelScope.launch {
        waterRepository.updateReminder(reminder)
    }

    fun deleteWaterReminder(reminder: WaterReminder) = viewModelScope.launch {
        waterRepository.deleteReminder(reminder)
    }

    fun addChecklistTask(task: ChecklistTask) = viewModelScope.launch {
        checklistRepository.addTask(task)
    }

    fun updateChecklistTask(task: ChecklistTask) = viewModelScope.launch {
        checklistRepository.updateTask(task)
    }

    fun deleteChecklistTask(task: ChecklistTask) = viewModelScope.launch {
        checklistRepository.deleteTask(task)
    }

    fun setChecklistTaskCompleted(
        task: ChecklistTask,
        date: LocalDate,
        completed: Boolean,
    ) = viewModelScope.launch {
        checklistRepository.setCompleted(task, date, completed)
    }

    fun deleteAllHealthData(onComplete: () -> Unit = {}) = viewModelScope.launch {
        healthRepository.deleteAllHealthData()
        reminderRepository.cancelAllScheduledReminders()
        repository.clearHealthPreferences()
        onComplete()
    }

    fun setGlucoseTargetRange(targetRange: GlucoseTargetRange?) = viewModelScope.launch {
        repository.setGlucoseTargetRange(targetRange)
    }

    fun setWaterGoal(goalMl: Int?) = viewModelScope.launch {
        repository.setWaterGoalMl(goalMl)
    }

    fun toggleFavoriteArticle(articleId: String) = viewModelScope.launch {
        repository.toggleFavoriteArticle(articleId)
    }

    fun recordArticleViewed(articleId: String) = viewModelScope.launch {
        repository.recordArticleViewed(articleId)
    }

    fun toggleFavoriteFood(foodId: String) = viewModelScope.launch {
        repository.toggleFavoriteFood(foodId)
    }

    fun recordFoodViewed(foodId: String) = viewModelScope.launch {
        repository.recordFoodViewed(foodId)
    }
}
