package rayzinnz.jobapplier.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prompt_template")
data class PromptTemplate(
    @PrimaryKey val id: Int = 1, // We only need one record for now
    val template: String
)
