package binary.souls.kannadamithra.data.dao

import androidx.room.*
import binary.souls.kannadamithra.data.models.ProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress")
    fun getAllProgress(): Flow<List<ProgressEntity>>

    @Query("SELECT * FROM progress WHERE category = :category")
    fun getProgressByCategory(category: String): Flow<ProgressEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: ProgressEntity)

    @Query("UPDATE progress SET wordsLearned = :learned, progressPercentage = :percentage, lastUpdated = :timestamp WHERE category = :category")
    suspend fun updateProgress(category: String, learned: Int, percentage: Float, timestamp: Long)
}
