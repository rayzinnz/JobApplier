package rayzinnz.jobapplier.ui.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import rayzinnz.jobapplier.data.preferences.SecurePreferencesManager
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val securePrefs: SecurePreferencesManager
) : ViewModel() {

    private val _providerUri = MutableStateFlow(securePrefs.getString(SecurePreferencesManager.KEY_PROVIDER_URI))
    val providerUri = _providerUri.asStateFlow()

    private val _apiKey = MutableStateFlow(securePrefs.getString(SecurePreferencesManager.KEY_API_KEY))
    val apiKey = _apiKey.asStateFlow()

    private val _cfUri = MutableStateFlow(securePrefs.getString(SecurePreferencesManager.KEY_CLOUDFLARE_URI))
    val cfUri = _cfUri.asStateFlow()

    private val _cfClientId = MutableStateFlow(securePrefs.getString(SecurePreferencesManager.KEY_CLOUDFLARE_CLIENT_ID))
    val cfClientId = _cfClientId.asStateFlow()

    private val _cfClientSecret = MutableStateFlow(securePrefs.getString(SecurePreferencesManager.KEY_CLOUDFLARE_CLIENT_SECRET))
    val cfClientSecret = _cfClientSecret.asStateFlow()

    fun updateProviderUri(value: String) {
        _providerUri.value = value
        securePrefs.saveString(SecurePreferencesManager.KEY_PROVIDER_URI, value)
    }

    fun updateApiKey(value: String) {
        _apiKey.value = value
        securePrefs.saveString(SecurePreferencesManager.KEY_API_KEY, value)
    }

    fun updateCfUri(value: String) {
        _cfUri.value = value
        securePrefs.saveString(SecurePreferencesManager.KEY_CLOUDFLARE_URI, value)
    }

    fun updateCfClientId(value: String) {
        _cfClientId.value = value
        securePrefs.saveString(SecurePreferencesManager.KEY_CLOUDFLARE_CLIENT_ID, value)
    }

    fun updateCfClientSecret(value: String) {
        _cfClientSecret.value = value
        securePrefs.saveString(SecurePreferencesManager.KEY_CLOUDFLARE_CLIENT_SECRET, value)
    }
}
