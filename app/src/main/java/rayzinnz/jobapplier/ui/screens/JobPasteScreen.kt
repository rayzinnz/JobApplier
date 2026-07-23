package rayzinnz.jobapplier.ui.screens

import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import rayzinnz.jobapplier.ui.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobPasteScreen(viewModel: JobViewModel, onNext: () -> Unit) {
    val context = LocalContext.current
    val markdown by viewModel.jobAdvertMarkdown.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Paste Job Advert") },
                actions = {
                    TextButton(onClick = onNext) {
                        Text("Next")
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
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    val clip = clipboard.primaryClip
                    if (clip != null && clip.itemCount > 0) {
                        val html = clip.getItemAt(0).htmlText ?: clip.getItemAt(0).text.toString()
                        viewModel.updateJobAdvertHtml(html)
                    }
                }) {
                    Text("Paste HTML")
                }
                
                OutlinedButton(onClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    val clip = android.content.ClipData.newPlainText("Markdown", markdown)
                    clipboard.setPrimaryClip(clip)
                }) {
                    Text("Copy Markdown")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = markdown,
                onValueChange = { viewModel.updateJobAdvertMarkdown(it) },
                label = { Text("Job Advert Markdown") },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
