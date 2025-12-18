package data.repository

import data.local.dao.LaunchDao
import data.local.dao.RocketDao
import data.local.entity.LaunchEntity
import data.local.entity.RocketEntity
import data.remote.SpacexApi
import domain.model.Launch
import domain.model.Rocket
import domain.repository.SpacexRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SpacexRepositoryImpl(
    private val api: SpacexApi,
    private val launchDao: LaunchDao,
    private val rocketDao: RocketDao
) : SpacexRepository {

    override fun observeLaunches(): Flow<List<Launch>> =
        launchDao.observeLaunches().map { list ->
            list.map { it.toDomain() }
        }

    override suspend fun getLaunch(id: String): Launch? =
        launchDao.getLaunch(id)?.toDomain()

    override fun observeRockets(): Flow<List<Rocket>> =
        rocketDao.observeRockets().map { list -> list.map { it.toDomain() } }

    override suspend fun refreshLaunches() {
        val remote = api.getLaunches()
        val entities = remote.map {
            LaunchEntity(
                id = it.id,
                name = it.name,
                dateUtc = it.date_utc,
                details = it.details
            )
        }
        launchDao.upsertAll(entities)
    }

    override suspend fun refreshRockets() {
        val remote = api.getRockets()
        val entities = remote.map {
            RocketEntity(id = it.id, name = it.name, description = it.description)
        }
        rocketDao.upsertAll(entities)
    }
}

private fun LaunchEntity.toDomain() = Launch(id, name, dateUtc, details)
private fun RocketEntity.toDomain() = Rocket(id, name, description)
