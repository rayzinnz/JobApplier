package rayzinnz.jobapplier.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import rayzinnz.jobapplier.BuildConfig
import rayzinnz.jobapplier.data.dao.UserDataDao
import rayzinnz.jobapplier.data.entity.UserData
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppInitializer @Inject constructor(
    private val userDataDao: UserDataDao
) {
    fun init() {
        if (BuildConfig.DEBUG) {
            CoroutineScope(Dispatchers.IO).launch {
                val existing = userDataDao.getUserData().firstOrNull()
                if (existing == null || existing.content.isEmpty()) {
                    userDataDao.insertUserData(UserData(content = DevDefaults.SAMPLE_CV))
                }
            }
        }
    }
}
