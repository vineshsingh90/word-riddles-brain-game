package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.Update
import com.example.model.SolvedLevelRecord
import com.example.model.UserProfile
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {

    @Query("SELECT * FROM user_profile WHERE id = :id LIMIT 1")
    fun observeUserProfile(id: Int = UserProfile.DEFAULT_PROFILE_ID): Flow<UserProfile?>

    @Query("SELECT * FROM user_profile WHERE id = :id LIMIT 1")
    suspend fun getUserProfile(id: Int = UserProfile.DEFAULT_PROFILE_ID): UserProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserProfile(profile: UserProfile)

    @Update
    suspend fun updateUserProfile(profile: UserProfile)

    @Query("SELECT * FROM solved_levels ORDER BY updatedAtMillis DESC")
    fun observeSolvedLevels(): Flow<List<SolvedLevelRecord>>

    @Query("SELECT * FROM solved_levels WHERE levelId = :levelId LIMIT 1")
    suspend fun getSolvedLevel(levelId: String): SolvedLevelRecord?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSolvedLevel(record: SolvedLevelRecord)

    @Query("DELETE FROM solved_levels")
    suspend fun deleteAllSolvedLevels()

    @Transaction
    suspend fun recordSolveAndUpdateProfile(
        record: SolvedLevelRecord,
        updatedProfile: UserProfile
    ) {
        upsertSolvedLevel(record)
        upsertUserProfile(updatedProfile)
    }

    @Transaction
    suspend fun resetAll(freshProfile: UserProfile) {
        deleteAllSolvedLevels()
        upsertUserProfile(freshProfile)
    }
}

@Database(
    entities = [UserProfile::class, SolvedLevelRecord::class],
    version = 1,
    exportSchema = false
)
abstract class GameDatabase : RoomDatabase() {
    abstract fun gameDao(): GameDao

    companion object {
        @Volatile
        private var INSTANCE: GameDatabase? = null

        fun getInstance(context: Context): GameDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    GameDatabase::class.java,
                    "word_riddles_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
