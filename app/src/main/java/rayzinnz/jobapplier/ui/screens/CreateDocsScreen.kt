package rayzinnz.jobapplier.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import rayzinnz.jobapplier.ui.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateDocsScreen(viewModel: JobViewModel) {
    val response by viewModel.llmResponse.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var scalePercentage by remember { mutableStateOf(100) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Docs") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { viewModel.generateAndSend("CV") },
                    modifier = Modifier.weight(1f),
                    enabled = !isLoading
                ) {
                    Text("Create CV")
                }
                Button(
                    onClick = { viewModel.generateAndSend("Cover Letter") },
                    modifier = Modifier.weight(1f),
                    enabled = !isLoading
                ) {
                    Text("Create Cover Letter")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isLoading) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                OutlinedTextField(
                    value = response,
                    onValueChange = { viewModel.updateLlmResponse(it) },
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    placeholder = { Text("LLM Response will appear here...") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Scale: ${scalePercentage}%")
                Slider(
                    value = scalePercentage.toFloat(),
                    onValueChange = { scalePercentage = it.toInt() },
                    valueRange = 50f..150f,
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                )
                Button(
                    onClick = { viewModel.saveAsPdf(scalePercentage) },
                    enabled = response.isNotEmpty()
                ) {
                    Text("Save PDF")
                }
            }
        }
    }
}
