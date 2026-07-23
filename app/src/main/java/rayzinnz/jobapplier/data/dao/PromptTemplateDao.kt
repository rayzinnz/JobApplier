package rayzinnz.jobapplier.data.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import rayzinnz.jobapplier.data.entity.PromptTemplate

@Dao
interface PromptTemplateDao {
    @Query("SELECT * FROM prompt_template WHERE id = 1")
    fun getPromptTemplate(): Flow<PromptTemplate?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPromptTemplate(promptTemplate: PromptTemplate)
}
