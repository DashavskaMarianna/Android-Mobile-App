package domain.repository

import domain.model.Launch
import domain.model.Rocket
import kotlinx.coroutines.flow.Flow

interface SpacexRepository {
    fun observeLaunches(): Flow<List<Launch>>
    suspend fun getLaunch(id: String): Launch?
    fun observeRockets(): Flow<List<Rocket>>

    suspend fun refreshLaunches()
    suspend fun refreshRockets()
}
