package rayzinnz.jobapplier.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import rayzinnz.jobapplier.ui.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LLMOutputScreen(viewModel: JobViewModel) {
    val response by viewModel.llmResponse.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var scalePercentage by remember { mutableStateOf(100) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("LLM Output") },
                actions = {
                    IconButton(onClick = { viewModel.sendToLlm() }) {
                        Icon(Icons.Default.Send, contentDescription = "Send")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Scale: ${scalePercentage}%")
                Slider(
                    value = scalePercentage.toFloat(),
                    onValueChange = { scalePercentage = it.toInt() },
                    valueRange = 50f..150f,
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                )
                Button(onClick = { viewModel.saveAsPdf(scalePercentage) }) {
                    Text("Save PDF")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                OutlinedTextField(
                    value = response,
                    onValueChange = { /* allow editing response before PDF */ },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
