package rayzinnz.jobapplier.data.preferences

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import rayzinnz.jobapplier.BuildConfig
import rayzinnz.jobapplier.util.DevDefaults
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecurePreferencesManager @Inject constructor(
    @ApplicationContext context: Context
) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val sharedPreferences = EncryptedSharedPreferences.create(
        context,
        "secure_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveString(key: String, value: String) {
        sharedPreferences.edit().putString(key, value).apply()
    }

    fun getString(key: String, defaultValue: String = ""): String {
        val value = sharedPreferences.getString(key, "") ?: ""
        if (value.isEmpty() && BuildConfig.DEBUG) {
            return when (key) {
                KEY_PROVIDER_URI -> DevDefaults.PROVIDER_URI
                KEY_API_KEY -> DevDefaults.API_KEY
                KEY_CLOUDFLARE_URI -> DevDefaults.CF_URI
                KEY_CLOUDFLARE_CLIENT_ID -> DevDefaults.CF_CLIENT_ID
                KEY_CLOUDFLARE_CLIENT_SECRET -> DevDefaults.CF_CLIENT_SECRET
                else -> defaultValue
            }
        }
        return if (value.isEmpty()) defaultValue else value
    }

    companion object {
        const val KEY_PROVIDER_URI = "provider_uri"
        const val KEY_API_KEY = "api_key"
        const val KEY_CLOUDFLARE_URI = "cloudflare_uri"
        const val KEY_CLOUDFLARE_CLIENT_ID = "cloudflare_client_id"
        const val KEY_CLOUDFLARE_CLIENT_SECRET = "cloudflare_client_secret"
    }
}
