package rayzinnz.jobapplier.data.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import rayzinnz.jobapplier.data.entity.UserData

@Dao
interface UserDataDao {
    @Query("SELECT * FROM user_data WHERE id = 1")
    fun getUserData(): Flow<UserData?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserData(userData: UserData)
}
