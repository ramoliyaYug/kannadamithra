package binary.souls.kannadamithra.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import binary.souls.kannadamithra.data.dao.WordDao
import binary.souls.kannadamithra.data.dao.ProgressDao
import binary.souls.kannadamithra.data.models.WordEntity
import binary.souls.kannadamithra.data.models.ProgressEntity

@Database(
    entities = [WordEntity::class, ProgressEntity::class],
    version = 1,
    exportSchema = false
)
abstract class KannadaDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDao
    abstract fun progressDao(): ProgressDao

    companion object {
        @Volatile
        private var INSTANCE: KannadaDatabase? = null

        fun getDatabase(context: Context): KannadaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    KannadaDatabase::class.java,
                    "kannada_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
