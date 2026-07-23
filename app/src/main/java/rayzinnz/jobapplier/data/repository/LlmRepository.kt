package rayzinnz.jobapplier.data.repository

import kotlinx.coroutines.flow.firstOrNull
import rayzinnz.jobapplier.data.dao.PromptTemplateDao
import rayzinnz.jobapplier.data.dao.UserDataDao
import rayzinnz.jobapplier.data.network.ChatCompletionRequest
import rayzinnz.jobapplier.data.network.ChatMessage
import rayzinnz.jobapplier.data.network.LlmApiService
import rayzinnz.jobapplier.data.preferences.SecurePreferencesManager
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LlmRepository @Inject constructor(
    private val userDataDao: UserDataDao,
    private val promptTemplateDao: PromptTemplateDao,
    private val securePrefs: SecurePreferencesManager,
    private val apiService: LlmApiService
) {
    suspend fun generatePrompt(documentType: String, jobAdvert: String): String {
        val userData = userDataDao.getUserData().firstOrNull()?.content ?: ""
        val template = promptTemplateDao.getPromptTemplate().firstOrNull()?.template ?: getDefaultTemplate()
        
        return template
            .replace("{{document_type}}", documentType)
            .replace("{{user_data}}", userData)
            .replace("{{job_advert}}", jobAdvert)
    }

    suspend fun callLlm(prompt: String): Result<String> {
        val providerUri = securePrefs.getString(SecurePreferencesManager.KEY_PROVIDER_URI)
        val apiKey = securePrefs.getString(SecurePreferencesManager.KEY_API_KEY)
        val cfUri = securePrefs.getString(SecurePreferencesManager.KEY_CLOUDFLARE_URI)
        val cfClientId = securePrefs.getString(SecurePreferencesManager.KEY_CLOUDFLARE_CLIENT_ID)
        val cfClientSecret = securePrefs.getString(SecurePreferencesManager.KEY_CLOUDFLARE_CLIENT_SECRET)

        val targetUrl = if (providerUri.isNotEmpty()) providerUri else cfUri
        if (targetUrl.isEmpty()) return Result.failure(Exception("No Provider URI or Cloudflare URI configured"))

        val headers = mutableMapOf<String, String>()
        if (cfClientId.isNotEmpty()) headers["CF-Access-Client-Id"] = cfClientId
        if (cfClientSecret.isNotEmpty()) headers["CF-Access-Client-Secret"] = cfClientSecret

        val request = ChatCompletionRequest(
            model = "gpt-4", // Or any model name, maybe make this configurable later
            messages = listOf(ChatMessage(role = "user", content = prompt))
        )

        return try {
            val response = apiService.getChatCompletion(
                url = targetUrl,
                apiKey = "Bearer $apiKey",
                headers = headers,
                request = request
            )
            val content = response.choices.firstOrNull()?.message?.content
            if (content != null) Result.success(content)
            else Result.failure(Exception("Empty response from LLM"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getDefaultTemplate(): String {
        return """
            Based on the following About Myself statement and CV Template Items, create a {{document_type}} targeted at the Job Advert. If some of my listed skills are too advanced for the advert, exclude them or reword them to be more suitable so that I do not appear overqualified. Please use UK English, do not use US language or spelling.

            ```About Myself
            {{user_data}}
            ```

            ``` Job Advert
            {{job_advert}}
            ```
        """.trimIndent()
    }
}
