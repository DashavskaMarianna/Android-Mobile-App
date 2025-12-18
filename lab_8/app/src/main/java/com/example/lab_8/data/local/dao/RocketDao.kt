package data.local.dao

import androidx.room.*
import data.local.entity.RocketEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RocketDao {
    @Query("SELECT * FROM rockets")
    fun observeRockets(): Flow<List<RocketEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<RocketEntity>)
}
