package domain.usecase

import domain.repository.SpacexRepository

class GetLaunchesUseCase(private val repo: SpacexRepository) {
    operator fun invoke() = repo.observeLaunches()
}
