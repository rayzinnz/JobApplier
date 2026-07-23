package rayzinnz.jobapplier.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import rayzinnz.jobapplier.data.dao.PromptTemplateDao
import rayzinnz.jobapplier.data.dao.UserDataDao
import rayzinnz.jobapplier.data.database.AppDatabase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "job_applier_db"
        ).addCallback(object : RoomDatabase.Callback() {
            // We can't easily insert here without a coroutine scope
            // But we can do it on first use or in Application class
        }).build()
    }

    @Provides
    fun provideUserDataDao(database: AppDatabase): UserDataDao {
        return database.userDataDao()
    }

    @Provides
    fun providePromptTemplateDao(database: AppDatabase): PromptTemplateDao {
        return database.promptTemplateDao()
    }
}
