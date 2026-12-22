package com.example

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.core.DiagnosticsReader
import com.example.core.StudioDiagnostics
import com.example.core.StudioModuleItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AppShellUiState(
    val isDarkTheme: Boolean = true,
    val selectedModule: StudioModuleItem? = null,
    val diagnostics: StudioDiagnostics,
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val _uiState = MutableStateFlow(
        AppShellUiState(
            isDarkTheme = true,
            diagnostics = DiagnosticsReader.read(application),
        ),
    )
    val uiState: StateFlow<AppShellUiState> = _uiState.asStateFlow()

    fun setDarkTheme(enabled: Boolean) {
        _uiState.update { it.copy(isDarkTheme = enabled) }
    }

    fun selectModule(item: StudioModuleItem?) {
        _uiState.update { it.copy(selectedModule = item) }
    }

    fun refreshDiagnostics() {
        _uiState.update {
            it.copy(diagnostics = DiagnosticsReader.read(getApplication()))
        }
    }
}
