package com.example.lab4

import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    // Room database (singleton)
    single { AppDatabase.get(androidContext()) }

    // Dao
    single { get<AppDatabase>().dao() }

    // Repository
    single { AppRepository(get()) }

    // ViewModels
    viewModel { SubjectsViewModel(get()) }

    // LabsViewModel потребує subjectId -> даємо параметр
    viewModel { (subjectId: Long) ->
        LabsViewModel(subjectId, get())
    }
}
