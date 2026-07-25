package rayzinnz.jobapplier

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import rayzinnz.jobapplier.ui.screens.*
import rayzinnz.jobapplier.ui.theme.JobApplierTheme
import rayzinnz.jobapplier.ui.viewmodel.JobViewModel
import rayzinnz.jobapplier.ui.viewmodel.SettingsViewModel
import rayzinnz.jobapplier.ui.viewmodel.UserDataViewModel
import rayzinnz.jobapplier.util.AppInitializer
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject lateinit var appInitializer: AppInitializer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appInitializer.init()
        enableEdgeToEdge()
        setContent {
            JobApplierTheme {
                JobApplierMainScreen()
            }
        }
    }
}

@Composable
fun JobApplierMainScreen() {
    val navController = rememberNavController()
    var currentDestination by rememberSaveable { mutableStateOf(MainDestination.APPLY.route) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            MainDestination.entries.forEach { destination ->
                item(
                    icon = { Icon(destination.icon, contentDescription = destination.label) },
                    label = { Text(destination.label) },
                    selected = currentDestination == destination.route,
                    onClick = {
                        currentDestination = destination.route
                        navController.navigate(destination.route) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) {
        val jobViewModel: JobViewModel = hiltViewModel()
        val settingsViewModel: SettingsViewModel = hiltViewModel()
        val userDataViewModel: UserDataViewModel = hiltViewModel()

        NavHost(
            navController = navController,
            startDestination = MainDestination.APPLY.route,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(MainDestination.APPLY.route) {
                JobPasteScreen(jobViewModel, onNext = { navController.navigate("create_docs") })
            }
            composable("create_docs") {
                CreateDocsScreen(jobViewModel)
            }
            composable(MainDestination.HISTORY.route) {
                PdfHistoryScreen()
            }
            composable(MainDestination.USER_DATA.route) {
                UserDataScreen(userDataViewModel)
            }
            composable(MainDestination.TEMPLATE.route) {
                PromptTemplateScreen(userDataViewModel)
            }
            composable(MainDestination.SETTINGS.route) {
                SettingsScreen(settingsViewModel)
            }
        }
    }
}

enum class MainDestination(val route: String, val label: String, val icon: ImageVector) {
    APPLY("apply", "Apply", Icons.Default.Work),
    HISTORY("history", "History", Icons.Default.History),
    USER_DATA("user_data", "My CV", Icons.Default.Person),
    TEMPLATE("template", "Template", Icons.Default.Description),
    SETTINGS("settings", "Settings", Icons.Default.Settings)
}
