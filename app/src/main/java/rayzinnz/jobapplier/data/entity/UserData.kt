package rayzinnz.jobapplier.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_data")
data class UserData(
    @PrimaryKey val id: Int = 1, // We only need one record for now
    val content: String
)
