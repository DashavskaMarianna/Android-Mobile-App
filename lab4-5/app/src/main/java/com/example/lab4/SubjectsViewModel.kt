package com.example.lab4

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SubjectsViewModel(private val repo: AppRepository) : ViewModel() {

    val subjects = repo.subjects()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun seedIfEmpty() {
        viewModelScope.launch {
            if (subjects.value.isEmpty()) {

                // 1) Мобільні додатки
                val sMobile = repo.addSubject("Мобільні додатки")
                repo.addLab(sMobile, "ЛР 1")
                repo.addLab(sMobile, "ЛР 2")
                repo.addLab(sMobile, "ЛР 3")

                // 2) Мережева безпека
                val sNetSec = repo.addSubject("Мережева безпека")
                repo.addLab(sNetSec, "ЛР 1")
                repo.addLab(sNetSec, "ЛР 2")
                repo.addLab(sNetSec, "ЛР 3")

                // 3) Розгортання ІКС
                val sDeploy = repo.addSubject("Розгортання ІКС")
                repo.addLab(sDeploy, "ЛР 1")
                repo.addLab(sDeploy, "ЛР 2")
                repo.addLab(sDeploy, "ЛР 3")

                // 4) Проектування ІКС
                val sDesign = repo.addSubject("Проектування ІКС")
                repo.addLab(sDesign, "ЛР 1")
                repo.addLab(sDesign, "ЛР 2")
                repo.addLab(sDesign, "ЛР 3")

                // 5) Економіка
                val sEcon = repo.addSubject("Економіка")
                repo.addLab(sEcon, "ЛР 1")
                repo.addLab(sEcon, "ЛР 2")
                repo.addLab(sEcon, "ЛР 3")
            }
        }
    }

}
