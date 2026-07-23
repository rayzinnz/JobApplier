package rayzinnz.jobapplier.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import rayzinnz.jobapplier.ui.viewmodel.UserDataViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PromptTemplateScreen(viewModel: UserDataViewModel) {
    val template by viewModel.promptTemplate.collectAsState()
    var text by remember { mutableStateOf(template) }

    LaunchedEffect(template) {
        if (text.isEmpty()) text = template
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Prompt Template") },
                actions = {
                    Button(onClick = { viewModel.savePromptTemplate(text) }) {
                        Text("Save")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text(
                "Use placeholders: {{document_type}}, {{user_data}}, {{job_advert}}",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
