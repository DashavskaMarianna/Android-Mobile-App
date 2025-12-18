package ui.features.launch_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ai.GeminiClient
import domain.model.Launch
import domain.usecase.GetLaunchDetailsUseCase
import domain.usecase.RefreshDataUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LaunchDetailsState(
    val item: Launch? = null,
    val loading: Boolean = false,
    val aiText: String? = null,
    val aiLoading: Boolean = false,
    val error: String? = null
)

class LaunchDetailsViewModel(
    private val id: String,
    private val getDetails: GetLaunchDetailsUseCase,
    private val refresh: RefreshDataUseCase,
    private val gemini: GeminiClient
) : ViewModel() {

    private val _state = MutableStateFlow(LaunchDetailsState())
    val state: StateFlow<LaunchDetailsState> = _state

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            runCatching { refresh.launches() } // підтягнути актуальні дані
            val item = getDetails(id)
            _state.update { it.copy(item = item, loading = false) }
        }
    }

    fun askGemini(apiKey: String) {
        val launch = state.value.item ?: return

        val prompt = buildString {
            appendLine("You are a helpful assistant.")
            appendLine("Make a short Ukrainian summary of this SpaceX launch:")
            appendLine("Name: ${launch.name}")
            appendLine("Date (UTC): ${launch.dateUtc}")
            appendLine("Details: ${launch.details ?: "No details"}")
            appendLine("Return 3-5 bullet points.")
        }

        // Локальний демо-текст (працює навіть без інтернету/квоти)
        fun demoSummary(): String = buildString {
            appendLine("(Demo) AI Summary")
            appendLine("• Назва: ${launch.name}")
            appendLine("• Дата (UTC): ${launch.dateUtc}")
            appendLine("• Опис: ${launch.details ?: "Немає деталей у SpaceX API"}")
            appendLine("• Висновок: Демо-резюме показується, коли Gemini API недоступний (квота/доступ).")
        }

        viewModelScope.launch {
            _state.update { it.copy(aiLoading = true, aiText = null) }

            val text = runCatching { gemini.summarize(apiKey, prompt) }
                .getOrElse { e ->
                    val msg = e.message.orEmpty()

                    val isQuotaOrPermission =
                        msg.contains("quota", ignoreCase = true) ||
                                msg.contains("RESOURCE_EXHAUSTED", ignoreCase = true) ||
                                msg.contains("PERMISSION_DENIED", ignoreCase = true) ||
                                msg.contains("429") ||
                                msg.contains("403")

                    if (isQuotaOrPermission) {
                        demoSummary()
                    } else {
                        "Gemini error: ${e.message}"
                    }
                }

            _state.update { it.copy(aiLoading = false, aiText = text) }
        }
    }
}

