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
fun PromptViewScreen(viewModel: JobViewModel, onNext: () -> Unit) {
    val prompt by viewModel.generatedPrompt.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var docType by remember { mutableStateOf("CV") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Prepare Prompt") },
                actions = {
                    TextButton(onClick = onNext) {
                        Text("Send to LLM")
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
                Text("Type: ")
                RadioButton(selected = docType == "CV", onClick = { docType = "CV" })
                Text("CV")
                RadioButton(selected = docType == "Cover Letter", onClick = { docType = "Cover Letter" })
                Text("Cover Letter")
                
                Spacer(modifier = Modifier.weight(1f))
                
                Button(onClick = { viewModel.preparePrompt(docType) }) {
                    Text("Generate Prompt")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                OutlinedTextField(
                    value = prompt,
                    onValueChange = { /* Optionally allow editing here if desired */ },
                    label = { Text("LLM Prompt") },
                    modifier = Modifier.fillMaxSize(),
                    readOnly = false // Allow tweaking
                )
            }
        }
    }
}
