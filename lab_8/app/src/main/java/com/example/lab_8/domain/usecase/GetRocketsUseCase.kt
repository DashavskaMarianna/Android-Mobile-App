package com.example.lab_8.domain.usecase

import domain.model.Rocket
import domain.repository.SpacexRepository
import kotlinx.coroutines.flow.Flow

class GetRocketsUseCase(
    private val repo: SpacexRepository
) {
    operator fun invoke(): Flow<List<Rocket>> {
        return repo.observeRockets()
    }
}
