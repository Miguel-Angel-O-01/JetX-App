package com.example.jetx.presentation.screen.services

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ServicesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ServicesUiState())
    val uiState: StateFlow<ServicesUiState> = _uiState.asStateFlow()

    fun selectCategory(category: ServiceCategoryType) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun toggleServiceSelection(serviceId: String) {
        _uiState.update { current ->
            val updated = current.services.map { item ->
                if (item.id == serviceId) item.copy(isSelected = !item.isSelected) else item
            }
            current.copy(services = updated)
        }
    }
}