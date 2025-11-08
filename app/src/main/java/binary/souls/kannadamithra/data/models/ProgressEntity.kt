package binary.souls.kannadamithra.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "progress")
data class ProgressEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val category: String,
    val wordsLearned: Int = 0,
    val totalWords: Int = 0,
    val progressPercentage: Float = 0f,
    val lastUpdated: Long = System.currentTimeMillis()
)
