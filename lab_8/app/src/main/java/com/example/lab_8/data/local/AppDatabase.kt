package data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import data.local.dao.LaunchDao
import data.local.dao.RocketDao
import data.local.entity.LaunchEntity
import data.local.entity.RocketEntity

@Database(
    entities = [LaunchEntity::class, RocketEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun launchDao(): LaunchDao
    abstract fun rocketDao(): RocketDao
}
