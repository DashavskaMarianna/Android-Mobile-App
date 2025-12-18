package domain.usecase

import domain.repository.SpacexRepository

class RefreshDataUseCase(private val repo: SpacexRepository) {
    suspend fun launches() = repo.refreshLaunches()
    suspend fun rockets() = repo.refreshRockets()
}
