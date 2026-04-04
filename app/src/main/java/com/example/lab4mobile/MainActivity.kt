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
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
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
    val coroutineScope = rememberCoroutineScope() // ← Добавьте эту строку
    var selectedDestination by remember { mutableStateOf<Destinations>(Destinations.Home) }

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    // Синхронизация выбранной вкладки с текущим маршрутом
    LaunchedEffect(currentRoute) {
        when {
            currentRoute == Destinations.Home.route -> selectedDestination = Destinations.Home
            currentRoute == Destinations.Theaters.route -> selectedDestination = Destinations.Theaters
            currentRoute == Destinations.Cinemas.route -> selectedDestination = Destinations.Cinemas
            currentRoute == Destinations.Cafes.route -> selectedDestination = Destinations.Cafes
            currentRoute == Destinations.Restaurants.route -> selectedDestination = Destinations.Restaurants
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
                                    contentDescription = destination.title
                                )
                            },
                            label = { Text(destination.title) }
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
                        text = "Меню",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    HorizontalDivider()
                    drawerDestinations.forEach { destination ->
                        NavigationDrawerItem(
                            label = { Text(destination.title) },
                            selected = false,
                            onClick = {
                                navigationActions.navigateTo(destination)
                                coroutineScope.launch { drawerState.close() } // ← Исправлено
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
                        title = { Text("Рекомендации по городу") },
                        navigationIcon = {
                            IconButton(onClick = {
                                coroutineScope.launch { drawerState.open() } // ← Исправлено
                            }) {
                                Icon(Icons.Default.Menu, contentDescription = "Меню")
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
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        tonalElevation = 8.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.Start
                        ) {
                            bottomNavDestinations.forEach { destination ->
                                NavigationBarItem(
                                    selected = selectedDestination == destination,
                                    onClick = {
                                        selectedDestination = destination
                                        navigationActions.navigateTo(destination)
                                    },
                                    icon = {
                                        Icon(
                                            destination.icon ?: Icons.Default.Menu,
                                            contentDescription = destination.title
                                        )
                                    },
                                    label = { Text(destination.title) },
                                    modifier = Modifier.wrapContentWidth()
                                )
                            }
                        }
                    }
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