package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.core.configureAppCheck
import com.example.ui.components.ModuleInfoBottomSheet
import com.example.ui.navigation.AppDestination
import com.example.ui.screens.projects.ProjectsScreen
import com.example.ui.screens.settings.SettingsScreen
import com.example.ui.screens.studio.VideoStudioHomeScreen
import com.example.ui.screens.workflow.WorkflowDirectorHomeScreen
import com.example.ui.theme.StudioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before UI, ViewModels, or AI calls.
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            val mainViewModel: MainViewModel = viewModel()
            val uiState by mainViewModel.uiState.collectAsStateWithLifecycle()

            StudioTheme(darkTheme = uiState.isDarkTheme) {
                StudioAppShell(
                    uiState = uiState,
                    onToggleDarkTheme = mainViewModel::setDarkTheme,
                    onSelectModule = mainViewModel::selectModule,
                    onRefreshDiagnostics = mainViewModel::refreshDiagnostics,
                )
            }
        }
    }
}

@Composable
private fun StudioAppShell(
    uiState: AppShellUiState,
    onToggleDarkTheme: (Boolean) -> Unit,
    onSelectModule: (com.example.core.StudioModuleItem?) -> Unit,
    onRefreshDiagnostics: () -> Unit,
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: AppDestination.STUDIO.route

    val navigateTo: (AppDestination) -> Unit = { destination ->
        navController.navigate(destination.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        AppDestination.entries.forEach { destination ->
                            val selected = currentRoute == destination.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTo(destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                        contentDescription = stringResource(destination.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(destination.labelRes),
                                        style = MaterialTheme.typography.labelSmall,
                                    )
                                },
                                modifier = Modifier.testTag(destination.testTag),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        AppDestination.entries.forEach { destination ->
                            val selected = currentRoute == destination.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTo(destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                        contentDescription = stringResource(destination.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(destination.labelRes),
                                        style = MaterialTheme.typography.labelSmall,
                                    )
                                },
                                modifier = Modifier.testTag(destination.testTag),
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.TopCenter,
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = AppDestination.STUDIO.route,
                    ) {
                        composable(AppDestination.STUDIO.route) {
                            VideoStudioHomeScreen(
                                diagnostics = uiState.diagnostics,
                                onModuleSelected = onSelectModule,
                                onOpenSettings = { navigateTo(AppDestination.SETTINGS) },
                            )
                        }
                        composable(AppDestination.WORKFLOWS.route) {
                            WorkflowDirectorHomeScreen(
                                diagnostics = uiState.diagnostics,
                                onModuleSelected = onSelectModule,
                                onOpenSettings = { navigateTo(AppDestination.SETTINGS) },
                            )
                        }
                        composable(AppDestination.PROJECTS.route) {
                            ProjectsScreen()
                        }
                        composable(AppDestination.SETTINGS.route) {
                            SettingsScreen(
                                isDarkTheme = uiState.isDarkTheme,
                                diagnostics = uiState.diagnostics,
                                onToggleDarkTheme = onToggleDarkTheme,
                                onRefreshDiagnostics = onRefreshDiagnostics,
                            )
                        }
                    }
                }
            }
        }
    }

    uiState.selectedModule?.let { selected ->
        ModuleInfoBottomSheet(
            item = selected,
            onDismiss = { onSelectModule(null) },
            onOpenSettings = { navigateTo(AppDestination.SETTINGS) },
        )
    }
}
