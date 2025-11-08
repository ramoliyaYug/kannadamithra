package binary.souls.kannadamithra.data.dao

import androidx.room.*
import binary.souls.kannadamithra.data.models.WordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {
    @Query("SELECT * FROM words ORDER BY createdAt DESC")
    fun getAllWords(): Flow<List<WordEntity>>

    @Query("SELECT * FROM words WHERE category = :category")
    fun getWordsByCategory(category: String): Flow<List<WordEntity>>

    @Query("SELECT * FROM words WHERE isSaved = 1 ORDER BY updatedAt DESC")
    fun getSavedWords(): Flow<List<WordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: WordEntity)

    @Delete
    suspend fun deleteWord(word: WordEntity)

    @Query("DELETE FROM words WHERE id = :wordId")
    suspend fun deleteWordById(wordId: Int)

    @Query("UPDATE words SET isSaved = :saved WHERE id = :wordId")
    suspend fun updateWordSavedStatus(wordId: Int, saved: Boolean)
}
