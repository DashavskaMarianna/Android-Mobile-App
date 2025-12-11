package com.example.lab4

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LabsViewModel(
    private val subjectId: Long,
    private val repo: AppRepository
) : ViewModel() {

    val labs = repo.labs(subjectId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateStatus(lab: LabEntity, status: LabStatus) {
        viewModelScope.launch {
            repo.updateLab(lab.copy(status = status))
        }
    }

    fun updateComment(lab: LabEntity, comment: String) {
        viewModelScope.launch {
            repo.updateLab(lab.copy(comment = comment))
        }
    }
}
