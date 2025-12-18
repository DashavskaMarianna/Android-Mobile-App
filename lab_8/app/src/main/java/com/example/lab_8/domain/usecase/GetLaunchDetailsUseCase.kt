package domain.usecase

import domain.repository.SpacexRepository

class GetLaunchDetailsUseCase(private val repo: SpacexRepository) {
    suspend operator fun invoke(id: String) = repo.getLaunch(id)
}
