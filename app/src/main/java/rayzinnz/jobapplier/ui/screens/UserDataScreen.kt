package rayzinnz.jobapplier.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import rayzinnz.jobapplier.ui.viewmodel.UserDataViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDataScreen(viewModel: UserDataViewModel) {
    val userData by viewModel.userData.collectAsState()
    var text by remember { mutableStateOf(userData) }

    // Update internal text when state changes from DB (initial load)
    LaunchedEffect(userData) {
        if (text.isEmpty()) text = userData
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My CV Data") },
                actions = {
                    Button(onClick = { viewModel.saveUserData(text) }) {
                        Text("Save")
                    }
                }
            )
        }
    ) { padding ->
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            placeholder = { Text("Enter your CV details, work history, notes in Markdown or plain text...") }
        )
    }
}
