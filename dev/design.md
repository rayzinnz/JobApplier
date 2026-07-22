

Store llm access urls, api keys and cloudflare secrets where?
For a single API key entered by the user, `EncryptedSharedPreferences` is often the simplest solution.
```Kotlin
encryptedPrefs.edit()  
	.putString("api_key", apiKey)  
	.apply()
```
Store decryption key in Android Keystore
