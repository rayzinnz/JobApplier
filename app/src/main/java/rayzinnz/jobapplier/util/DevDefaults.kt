package rayzinnz.jobapplier.util

object DevDefaults {
    const val SAMPLE_CV = """
# John Doe
Software Engineer with 5+ years of experience in Android Development.

## Work History
### Tech Corp (2020 - Present)
- Lead developer for the flagship Android app.
- Migrated legacy XML layouts to Jetpack Compose.
- Integrated OpenAI API for smart features.

### StartUp Inc (2018 - 2020)
- Developed various client apps using Kotlin and Java.
- Improved app performance by 30% through background optimization.

## Skills
- Kotlin, Java, Jetpack Compose, Hilt, Room, Retrofit.
- LLM Integration, Prompt Engineering.
"""

    const val PROVIDER_URI = "https://api.openai.com/v1/chat/completions"
    const val API_KEY = "sk-dev-placeholder-key"
    const val CF_URI = "https://your-worker.your-subdomain.workers.dev"
    const val CF_CLIENT_ID = "dev-client-id"
    const val CF_CLIENT_SECRET = "dev-client-secret"
}
