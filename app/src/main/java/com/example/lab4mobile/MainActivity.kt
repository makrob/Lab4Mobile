package com.example.lab4mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.lab4mobile.navigation.*
import com.example.lab4mobile.ui.screens.theme.Lab4mobileTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalDensity
import kotlin.math.roundToInt
import androidx.compose.ui.res.stringResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab4mobileTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val configuration = LocalConfiguration.current
    val isLandscapeOrTablet = configuration.screenWidthDp >= 600

    val navController = rememberNavController()
    val navigationActions = rememberNavigationActions(navController)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    var selectedDestination by remember { mutableStateOf<Destinations>(Destinations.Home) }

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    LaunchedEffect(currentRoute) {
        when (currentRoute) {
            Destinations.Home.route -> selectedDestination = Destinations.Home
            Destinations.Theaters.route -> selectedDestination = Destinations.Theaters
            Destinations.Cinemas.route -> selectedDestination = Destinations.Cinemas
            Destinations.Cafes.route -> selectedDestination = Destinations.Cafes
            Destinations.Restaurants.route -> selectedDestination = Destinations.Restaurants
            Destinations.Museums.route -> selectedDestination = Destinations.Museums
            Destinations.Parks.route -> selectedDestination = Destinations.Parks
            else -> { }
        }
    }

    if (isLandscapeOrTablet) {
        Row(modifier = Modifier.fillMaxSize()) {
            NavigationRail(
                modifier = Modifier.fillMaxHeight(),
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ) {
                Column(
                    modifier = Modifier.fillMaxHeight(),
                    verticalArrangement = Arrangement.Top
                ) {
                    bottomNavDestinations.forEach { destination ->
                        NavigationRailItem(
                            selected = selectedDestination == destination,
                            onClick = {
                                selectedDestination = destination
                                navigationActions.navigateTo(destination)
                            },
                            icon = {
                                Icon(
                                    destination.icon ?: Icons.Default.Menu,
                                    contentDescription = stringResource(destination.titleResId)
                                )
                            },
                            label = { Text(stringResource(destination.titleResId)) }
                        )
                    }
                }
            }

            NavGraph(
                modifier = Modifier.weight(1f),
                navigationActions = navigationActions
            )
        }
    } else {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    Text(
                        text = stringResource(R.string.menu_title),
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    HorizontalDivider()
                    drawerDestinations.forEach { destination ->
                        NavigationDrawerItem(
                            label = { Text(stringResource(destination.titleResId)) },
                            selected = selectedDestination == destination,
                            onClick = {
                                selectedDestination = destination
                                navigationActions.navigateTo(destination)
                                coroutineScope.launch { drawerState.close() }
                            },
                            icon = {
                                if (destination.icon != null) {
                                    Icon(destination.icon, contentDescription = null)
                                }
                            },
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                        )
                    }
                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(stringResource(R.string.app_title)) },
                        navigationIcon = {
                            IconButton(onClick = {
                                coroutineScope.launch { drawerState.open() }
                            }) {
                                Icon(Icons.Default.Menu, contentDescription = stringResource(R.string.menu_title))
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            titleContentColor = MaterialTheme.colorScheme.onPrimary,
                            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                },
                bottomBar = {
                    ScrollableBottomNavigation(
                        selectedDestination = selectedDestination,
                        onDestinationClick = { destination ->
                            selectedDestination = destination
                            navigationActions.navigateTo(destination)
                        }
                    )
                }
            ) { paddingValues ->
                Box(modifier = Modifier.padding(paddingValues)) {
                    NavGraph(
                        modifier = Modifier.fillMaxSize(),
                        navigationActions = navigationActions
                    )
                }
            }
        }
    }
}

@Composable
fun ScrollableBottomNavigation(
    selectedDestination: Destinations,
    onDestinationClick: (Destinations) -> Unit
) {
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    val density = LocalDensity.current

    val itemWidth = 85.dp

    LaunchedEffect(selectedDestination) {
        val selectedIndex = bottomNavDestinations.indexOf(selectedDestination)
        if (selectedIndex != -1) {
            val targetScroll = if (selectedIndex > 0) {
                (selectedIndex - 1) * with(density) { itemWidth.toPx() }
            } else {
                0f
            }
            coroutineScope.launch {
                scrollState.animateScrollTo(targetScroll.roundToInt())
            }
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        tonalElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(scrollState)
                .wrapContentHeight(),
            horizontalArrangement = Arrangement.Start
        ) {
            bottomNavDestinations.forEach { destination ->
                Column(
                    modifier = Modifier
                        .width(itemWidth)
                        .wrapContentHeight()
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    IconButton(
                        onClick = { onDestinationClick(destination) },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            destination.icon ?: Icons.Default.Menu,
                            contentDescription = stringResource(destination.titleResId),
                            modifier = Modifier.size(24.dp),
                            tint = if (selectedDestination == destination)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = stringResource(destination.titleResId),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (selectedDestination == destination)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        modifier = Modifier.padding(top = 1.dp)
                    )
                }
            }
        }
    }
}