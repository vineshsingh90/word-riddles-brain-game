package com.example

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.ads.AdMobRewardAdCoordinator
import com.example.data.local.AppPreferences
import com.example.data.local.ThemeMode
import com.example.data.repository.GameProgressRepository
import com.example.data.review.PlayInAppReviewCoordinator
import com.example.data.update.InAppUpdateCoordinator
import com.example.data.update.InAppUpdateUiState
import com.example.data.update.PlayInAppUpdateCoordinator
import com.example.ui.screens.AnimatedSplashScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PlayScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StatsScreen
import com.example.ui.theme.WordRiddlesTheme
import com.example.ui.viewmodel.DashboardUiState
import com.example.ui.viewmodel.GameViewModel

const val ROUTE_HOME = "home"
const val ROUTE_STATS = "stats"
const val ROUTE_PROFILE = "profile"
const val ROUTE_SETTINGS = "settings"
const val ROUTE_PLAY = "play"

private data class NavDestinationItem(
    val route: String,
    val labelResId: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TopLevelDestinations = listOf(
    NavDestinationItem(
        route = ROUTE_HOME,
        labelResId = R.string.nav_play,
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_tab_play"
    ),
    NavDestinationItem(
        route = ROUTE_STATS,
        labelResId = R.string.nav_stats,
        selectedIcon = Icons.Rounded.Psychology,
        unselectedIcon = Icons.Outlined.Psychology,
        testTag = "nav_tab_stats"
    ),
    NavDestinationItem(
        route = ROUTE_PROFILE,
        labelResId = R.string.nav_profile,
        selectedIcon = Icons.Rounded.Person,
        unselectedIcon = Icons.Outlined.Person,
        testTag = "nav_tab_profile"
    ),
    NavDestinationItem(
        route = ROUTE_SETTINGS,
        labelResId = R.string.nav_settings,
        selectedIcon = Icons.Rounded.Settings,
        unselectedIcon = Icons.Outlined.Settings,
        testTag = "nav_tab_settings"
    )
)

class MainActivity : ComponentActivity() {

    private lateinit var inAppUpdateCoordinator: PlayInAppUpdateCoordinator

    private val inAppUpdateLauncher = registerForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        inAppUpdateCoordinator.handleUpdateFlowResult(result.resultCode)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        applyImmersiveFullscreen()
        inAppUpdateCoordinator = PlayInAppUpdateCoordinator(
            context = applicationContext,
            appPreferences = AppPreferences(applicationContext)
        )
        inAppUpdateCoordinator.registerUpdateLauncher(inAppUpdateLauncher)
        inAppUpdateCoordinator.checkAndStartUpdateIfNeeded()

        setContent {
            MainAppRoot(inAppUpdateCoordinator = inAppUpdateCoordinator)
        }
    }

    override fun onResume() {
        super.onResume()
        applyImmersiveFullscreen()
        inAppUpdateCoordinator.onResumeCheck()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            applyImmersiveFullscreen()
        }
    }

    override fun onDestroy() {
        inAppUpdateCoordinator.unregister()
        super.onDestroy()
    }

    private fun applyImmersiveFullscreen() {
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
    }
}

@Composable
private fun MainAppRoot(inAppUpdateCoordinator: InAppUpdateCoordinator) {
    val viewModel: GameViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val prefs = AppPreferences(app)
                val rewardAdCoordinator = AdMobRewardAdCoordinator(app).also {
                    it.initializeAndPreload()
                }
                GameViewModel(
                    repository = GameProgressRepository(app),
                    appPreferences = prefs,
                    inAppReviewCoordinator = PlayInAppReviewCoordinator(app, prefs),
                    rewardAdCoordinator = rewardAdCoordinator
                )
            }
        }
    )

    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()
    val isDarkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    var showSplash by rememberSaveable { mutableStateOf(true) }

    WordRiddlesTheme(darkTheme = isDarkTheme) {
        val view = LocalView.current
        if (!view.isInEditMode) {
            LaunchedEffect(showSplash, isDarkTheme) {
                val window = (view.context as? Activity)?.window
                if (window != null) {
                    val controller = WindowCompat.getInsetsController(window, view)
                    val useDarkIcons = !isDarkTheme && !showSplash
                    controller.isAppearanceLightStatusBars = useDarkIcons
                    controller.isAppearanceLightNavigationBars = useDarkIcons
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = if (showSplash) {
                    Modifier
                        .fillMaxSize()
                        .clearAndSetSemantics {}
                } else {
                    Modifier.fillMaxSize()
                }
            ) {
                MainAppShell(
                    viewModel = viewModel,
                    inAppUpdateCoordinator = inAppUpdateCoordinator,
                    themeMode = themeMode,
                    isDarkTheme = isDarkTheme
                )
            }

            AnimatedVisibility(
                visible = showSplash,
                exit = fadeOut(animationSpec = tween(durationMillis = 380)) +
                    scaleOut(targetScale = 1.06f, animationSpec = tween(durationMillis = 380))
            ) {
                AnimatedSplashScreen(
                    onSplashFinished = { showSplash = false }
                )
            }
        }
    }
}

@Composable
private fun MainAppShell(
    viewModel: GameViewModel,
    inAppUpdateCoordinator: InAppUpdateCoordinator,
    themeMode: ThemeMode,
    isDarkTheme: Boolean
) {
    val dashboardState by viewModel.dashboardState.collectAsStateWithLifecycle()
    val activePuzzle by viewModel.activePuzzle.collectAsStateWithLifecycle()
    val largeRiddleText by viewModel.largeRiddleText.collectAsStateWithLifecycle()
    val loadingRewardAdPlacement by viewModel.loadingRewardAdPlacement.collectAsStateWithLifecycle()
    val dailyCheckInState by viewModel.dailyCheckInState.collectAsStateWithLifecycle()
    val updateUiState by inAppUpdateCoordinator.updateState.collectAsStateWithLifecycle()
    val snackbarMsg by viewModel.snackbarMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val activity = LocalContext.current.findActivity()
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner, viewModel) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_START) {
                viewModel.checkDailyCheckIn()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(snackbarMsg) {
        val msg = snackbarMsg ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.consumeSnackbar()
    }

    LaunchedEffect(updateUiState) {
        if (updateUiState is InAppUpdateUiState.ReadyToInstall) {
            val result = snackbarHostState.showSnackbar(
                message = "An update has finished downloading.",
                actionLabel = "Restart",
                duration = SnackbarDuration.Indefinite
            )
            if (result == SnackbarResult.ActionPerformed) {
                inAppUpdateCoordinator.completeFlexibleUpdate()
            }
        }
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_HOME
    val showNavigationChrome = currentRoute != ROUTE_PLAY

    val profile = (dashboardState as? DashboardUiState.Success)?.profile
    val currentCoins = profile?.coins ?: 0L
    val hapticsEnabled = profile?.hapticsEnabled ?: true
    val onToggleTheme: () -> Unit = { viewModel.toggleLightDarkTheme(isDarkTheme) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp
        val screenSafeInsetsModifier = if (useNavRail) {
            Modifier.windowInsetsPadding(
                WindowInsets.safeDrawing.only(
                    WindowInsetsSides.Top + WindowInsetsSides.End + WindowInsetsSides.Bottom
                )
            )
        } else {
            Modifier.windowInsetsPadding(
                WindowInsets.safeDrawing.only(
                    WindowInsetsSides.Top + WindowInsetsSides.Horizontal
                )
            )
        }

        Scaffold(
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = if (!showNavigationChrome || useNavRail) {
                        Modifier.windowInsetsPadding(
                            WindowInsets.safeDrawing.only(
                                WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom
                            )
                        )
                    } else {
                        Modifier
                    }
                )
            },
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (showNavigationChrome && !useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        TopLevelDestinations.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(item.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = stringResource(item.labelResId)
                                    )
                                },
                                label = { Text(stringResource(item.labelResId)) },
                                modifier = Modifier.testTag(item.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showNavigationChrome && useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        windowInsets = WindowInsets.safeDrawing.only(
                            WindowInsetsSides.Start + WindowInsetsSides.Vertical
                        )
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.verticalScroll(rememberScrollState())
                        ) {
                            TopLevelDestinations.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        navController.navigate(item.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = stringResource(item.labelResId)
                                        )
                                    },
                                    label = { Text(stringResource(item.labelResId)) },
                                    modifier = Modifier.testTag(item.testTag)
                                )
                            }
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(ROUTE_HOME) {
                        HomeScreen(
                            state = dashboardState,
                            isDarkTheme = isDarkTheme,
                            onToggleTheme = onToggleTheme,
                            onPlayLevel = { levelId, isDaily ->
                                viewModel.startLevel(levelId, isDaily)
                                navController.navigate(ROUTE_PLAY)
                            },
                            dailyCheckInState = dailyCheckInState,
                            onClaimDailyCheckIn = viewModel::checkDailyCheckIn,
                            modifier = screenSafeInsetsModifier
                        )
                    }
                    composable(ROUTE_STATS) {
                        StatsScreen(
                            state = dashboardState,
                            isDarkTheme = isDarkTheme,
                            onToggleTheme = onToggleTheme,
                            modifier = screenSafeInsetsModifier
                        )
                    }
                    composable(ROUTE_PROFILE) {
                        ProfileScreen(
                            state = dashboardState,
                            isDarkTheme = isDarkTheme,
                            onToggleTheme = onToggleTheme,
                            onUpdateDisplayName = viewModel::updateDisplayName,
                            modifier = screenSafeInsetsModifier
                        )
                    }
                    composable(ROUTE_SETTINGS) {
                        SettingsScreen(
                            state = dashboardState,
                            themeMode = themeMode,
                            isDarkTheme = isDarkTheme,
                            largeRiddleText = largeRiddleText,
                            onToggleTheme = onToggleTheme,
                            onSelectThemeMode = viewModel::setThemeMode,
                            onToggleLargeRiddleText = viewModel::setLargeRiddleText,
                            onToggleHaptics = viewModel::toggleHaptics,
                            onResetProgress = viewModel::resetAllProgress,
                            modifier = screenSafeInsetsModifier
                        )
                    }
                    composable(ROUTE_PLAY) {
                        val puzzle = activePuzzle
                        if (puzzle != null) {
                            PlayScreen(
                                puzzleState = puzzle,
                                coins = currentCoins,
                                hapticsEnabled = hapticsEnabled,
                                isDarkTheme = isDarkTheme,
                                largeRiddleText = largeRiddleText,
                                loadingRewardAdPlacement = loadingRewardAdPlacement,
                                onToggleTheme = onToggleTheme,
                                onBack = {
                                    viewModel.closePuzzle()
                                    navController.popBackStack()
                                    viewModel.launchInAppReviewIfReady(activity) {}
                                },
                                onTapAvailableTile = viewModel::onTapAvailableTile,
                                onTapPlacedSlot = viewModel::onTapPlacedSlot,
                                onClearPlaced = viewModel::onClearPlaced,
                                onShuffleTiles = viewModel::onShuffleTiles,
                                onSubmitQuizOption = viewModel::onSubmitQuizOption,
                                onTapInteractiveOption = viewModel::onTapInteractiveOption,
                                onUseRevealHint = { viewModel.useRevealOrEliminateHint(activity) },
                                onUseClueHint = { viewModel.useClueHint(activity) },
                                onUseSkipLevel = { viewModel.useSkipLevel(activity) },
                                onNextLevel = { nextId ->
                                    viewModel.dismissSolvedModal()
                                    viewModel.launchInAppReviewIfReady(activity) {
                                        viewModel.startLevel(nextId, isDaily = false)
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
