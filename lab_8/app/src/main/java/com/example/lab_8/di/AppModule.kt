package com.example.lab_8.di

import ai.GeminiClient
import android.content.Context
import androidx.room.Room
import data.local.AppDatabase
import data.remote.SpacexApi
import data.repository.SpacexRepositoryImpl
import domain.repository.SpacexRepository
import domain.usecase.*
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.moshi.MoshiConverterFactory
import ui.features.launch_details.LaunchDetailsViewModel
import ui.features.launches.LaunchesViewModel
import com.example.lab_8.ui.features.rockets.RocketsViewModel
import com.example.lab_8.ui.features.settings.SettingsViewModel
import com.example.lab_8.domain.usecase.GetRocketsUseCase

val appModule = module {

    single {
        val interceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        OkHttpClient.Builder().addInterceptor(interceptor).build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://api.spacexdata.com/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SpacexApi::class.java)
    }

    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "spacex_db"
        ).build()
    }

    single { get<AppDatabase>().launchDao() }
    single { get<AppDatabase>().rocketDao() }

    single<SpacexRepository> { SpacexRepositoryImpl(get(), get(), get()) }

    single { GetLaunchesUseCase(get()) }
    single { GetLaunchDetailsUseCase(get()) }
    single { GetRocketsUseCase(get()) }
    single { RefreshDataUseCase(get()) }

    single { GeminiClient(context = androidContext()) }

    viewModel { LaunchesViewModel(get(), get()) }
    viewModel { (id: String) -> LaunchDetailsViewModel(id, get(), get(), get()) }
    viewModel { RocketsViewModel(get(), get()) }
    viewModel { SettingsViewModel() }
}
