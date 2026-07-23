package rayzinnz.jobapplier.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import rayzinnz.jobapplier.ui.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: SettingsViewModel) {
    val providerUri by viewModel.providerUri.collectAsState()
    val apiKey by viewModel.apiKey.collectAsState()
    val cfUri by viewModel.cfUri.collectAsState()
    val cfClientId by viewModel.cfClientId.collectAsState()
    val cfClientSecret by viewModel.cfClientSecret.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Settings") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("LLM Provider Settings", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = providerUri,
                onValueChange = { viewModel.updateProviderUri(it) },
                label = { Text("Provider URI (e.g. OpenAI URL)") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = apiKey,
                onValueChange = { viewModel.updateApiKey(it) },
                label = { Text("API Key") },
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider()

            Text("Cloudflare Access Settings (Optional)", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = cfUri,
                onValueChange = { viewModel.updateCfUri(it) },
                label = { Text("Cloudflare Gateway URI") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = cfClientId,
                onValueChange = { viewModel.updateCfClientId(it) },
                label = { Text("Client ID") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = cfClientSecret,
                onValueChange = { viewModel.updateCfClientSecret(it) },
                label = { Text("Client Secret") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
