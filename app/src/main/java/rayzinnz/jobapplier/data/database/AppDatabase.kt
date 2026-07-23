package rayzinnz.jobapplier.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import rayzinnz.jobapplier.data.dao.PromptTemplateDao
import rayzinnz.jobapplier.data.dao.UserDataDao
import rayzinnz.jobapplier.data.entity.PromptTemplate
import rayzinnz.jobapplier.data.entity.UserData

@Database(entities = [UserData::class, PromptTemplate::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDataDao(): UserDataDao
    abstract fun promptTemplateDao(): PromptTemplateDao
}
