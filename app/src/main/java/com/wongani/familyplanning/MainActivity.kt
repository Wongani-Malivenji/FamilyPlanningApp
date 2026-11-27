package com.wongani.familyplanning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.wongani.familyplanning.ui.components.AppTopBar
import com.wongani.familyplanning.ui.components.GroupCallDialog
import com.wongani.familyplanning.ui.components.GroupChatDialog
import com.wongani.familyplanning.ui.screens.CompletedPlansScreen
import com.wongani.familyplanning.ui.screens.LoginScreen
import com.wongani.familyplanning.ui.screens.MembersScreen
import com.wongani.familyplanning.ui.screens.MyTasksScreen
import com.wongani.familyplanning.ui.screens.PendingApprovalsDialog
import com.wongani.familyplanning.ui.screens.PlanDetailScreen
import com.wongani.familyplanning.ui.screens.PlansListScreen
import com.wongani.familyplanning.ui.screens.SignUpScreen
import com.wongani.familyplanning.ui.theme.FamilyPlanningTheme
import com.wongani.familyplanning.ui.theme.PrimaryGreen
import com.wongani.familyplanning.ui.theme.SecondaryContainer
import com.wongani.familyplanning.ui.viewmodel.FamilyViewModel
import com.wongani.familyplanning.ui.viewmodel.FamilyViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewModel: FamilyViewModel by viewModels {
        FamilyViewModelFactory((application as FamilyPlanningApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FamilyPlanningTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val isLoggedIn by viewModel.isLoggedIn.collectAsState()
                    var authScreen by remember { mutableStateOf("login") }

                    if (!isLoggedIn) {
                        if (authScreen == "signup") {
                            SignUpScreen(
                                viewModel = viewModel,
                                onNavigateToLogin = { authScreen = "login" }
                            )
                        } else {
                            LoginScreen(
                                viewModel = viewModel,
                                onNavigateToSignUp = { authScreen = "signup" }
                            )
                        }
                    } else {
                        FamilyPlanningApp(
                            viewModel = viewModel,
                            onNavigateToSignUp = {
                                viewModel.logout()
                                authScreen = "signup"
                            },
                            onLogout = {
                                viewModel.logout()
                                authScreen = "login"
                            }
                        )
                    }
                }
            }
        }
    }
}

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Plans : Screen("plans", "Plans", Icons.AutoMirrored.Filled.FormatListBulleted)
    object MyTasks : Screen("my_tasks", "My Tasks", Icons.AutoMirrored.Filled.Assignment)
    object Members : Screen("members", "Family", Icons.Default.Group)
    object Completed : Screen("completed", "Archive", Icons.Default.CheckCircle)
}

@Composable
fun FamilyPlanningApp(
    viewModel: FamilyViewModel,
    onNavigateToSignUp: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val currentUser by viewModel.currentUser.collectAsState()
    val allMembers by viewModel.allMembers.collectAsState()
    val pendingMembers by viewModel.pendingMembers.collectAsState()

    var showGroupCallDialog by remember { mutableStateOf(false) }
    var showGroupChatDialog by remember { mutableStateOf(false) }
    var showPendingApprovalsDialog by remember { mutableStateOf(false) }

    val bottomNavItems = listOf(
        Screen.Plans,
        Screen.MyTasks,
        Screen.Members,
        Screen.Completed
    )

    val isTopLevelDestination = bottomNavItems.any { it.route == currentRoute }

    Scaffold(
        topBar = {
            if (isTopLevelDestination) {
                AppTopBar(
                    currentUser = currentUser,
                    allMembers = allMembers,
                    pendingCount = pendingMembers.size,
                    onSelectUser = { viewModel.switchCurrentUser(it) },
                    onOpenPendingApprovals = { showPendingApprovalsDialog = true },
                    onStartGroupCall = { showGroupCallDialog = true },
                    onOpenGroupChat = { showGroupChatDialog = true },
                    onNavigateToSignUp = onNavigateToSignUp,
                    onLogout = onLogout,
                    title = when (currentRoute) {
                        Screen.MyTasks.route -> "My Responsibilities"
                        Screen.Members.route -> "Family Roster"
                        Screen.Completed.route -> "Completed Plans"
                        else -> "Family Planner"
                    }
                )
            }
        },
        bottomBar = {
            if (isTopLevelDestination) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    bottomNavItems.forEach { screen ->
                        val selected = currentRoute == screen.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PrimaryGreen,
                                selectedTextColor = PrimaryGreen,
                                indicatorColor = SecondaryContainer
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Plans.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Plans.route) {
                PlansListScreen(
                    viewModel = viewModel,
                    onPlanClick = { planId ->
                        navController.navigate("plan_detail/$planId")
                    }
                )
            }

            composable(Screen.MyTasks.route) {
                MyTasksScreen(
                    viewModel = viewModel,
                    onNavigateToPlan = { planId ->
                        navController.navigate("plan_detail/$planId")
                    }
                )
            }

            composable(Screen.Members.route) {
                MembersScreen(
                    viewModel = viewModel,
                    onOpenPendingApprovals = { showPendingApprovalsDialog = true }
                )
            }

            composable(Screen.Completed.route) {
                CompletedPlansScreen(
                    viewModel = viewModel,
                    onPlanClick = { planId ->
                        navController.navigate("plan_detail/$planId")
                    }
                )
            }

            composable(
                route = "plan_detail/{planId}",
                arguments = listOf(navArgument("planId") { type = NavType.LongType })
            ) { backStackEntry ->
                val planId = backStackEntry.arguments?.getLong("planId") ?: 0L
                PlanDetailScreen(
                    planId = planId,
                    viewModel = viewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }

    if (showGroupCallDialog) {
        GroupCallDialog(
            members = allMembers,
            onDismiss = { showGroupCallDialog = false }
        )
    }

    if (showGroupChatDialog) {
        GroupChatDialog(
            viewModel = viewModel,
            onDismiss = { showGroupChatDialog = false }
        )
    }

    if (showPendingApprovalsDialog) {
        PendingApprovalsDialog(
            viewModel = viewModel,
            onDismiss = { showPendingApprovalsDialog = false }
        )
    }
}
